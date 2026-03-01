package com.uacademy.demo.service;

import com.uacademy.demo.dto.LoginRequest;
import com.uacademy.demo.dto.LoginResponse;
import com.uacademy.demo.dto.RegisterRequest;
import com.uacademy.demo.dto.RegisterResponse;
import com.uacademy.demo.dto.VerifyOtpRequest;
import com.uacademy.demo.entity.OtpToken;
import com.uacademy.demo.entity.User;
import com.uacademy.demo.entity.UserType;
import com.uacademy.demo.repository.OtpTokenRepository;
import com.uacademy.demo.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDateTime;
import java.util.Optional;
import java.util.Random;

@Service
public class AuthenticationService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private OtpTokenRepository otpTokenRepository;

    @Autowired
    private JwtService jwtService;

    private final BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

    public LoginResponse login(LoginRequest request) {
        Optional<User> userOptional = userRepository.findByEmail(request.getEmail());
        
        if (userOptional.isEmpty()) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "User not found or incorrect password");
        }

        User user = userOptional.get();

        if (!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "User not found or incorrect password");
        }

        if (!user.getIsVerified()) {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN, "User email not verified. Please verify your email first.");
        }

        String token = jwtService.generateToken(user.getId(), user.getEmail());

        return new LoginResponse(
                user.getId(),
                user.getEmail(),
                user.getUserType().name(),
                token,
                user.getBalance()
        );
    }

    public RegisterResponse register(RegisterRequest request) {
        // Validation
        validateRegistrationRequest(request);

        if (userRepository.existsByEmail(request.getEmail())) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Email already exists");
        }

        if (userRepository.existsByPhone(request.getPhone())) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Phone already exists");
        }

        if (!request.getPassword().equals(request.getRepeatPassword())) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Passwords do not match");
        }

        // Create user
        User user = new User();
        user.setName(request.getName());
        user.setSurname(request.getSurname());
        user.setPhone(request.getPhone());
        user.setEmail(request.getEmail());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setUserType(UserType.valueOf(request.getUserType()));
        user.setIsVerified(false);

        if (request.getBirthday() != null && !request.getBirthday().isEmpty()) {
            user.setBirthday(java.time.LocalDate.parse(request.getBirthday()));
        }

        // Teacher-specific fields
        if (UserType.TEACHER.name().equals(request.getUserType())) {
            user.setTitle(request.getTitle());
            user.setDescription(request.getDescription());
            user.setProfilePictureUrl(request.getProfile_picture_url());
            user.setAverageRating(0.0);
            user.setTotalReviews(0);
            user.setStudentCount(0);
        }

        userRepository.save(user);

        // Generate and send OTP
        generateAndSendOtp(request.getEmail());

        return new RegisterResponse(
                "User registered successfully, OTP sent for verification",
                request.getUserType(),
                false
        );
    }

    public void verifyOtp(VerifyOtpRequest request) {
        Optional<OtpToken> otpTokenOptional = otpTokenRepository.findByEmailAndOtp(request.getEmail(), request.getOtp());

        if (otpTokenOptional.isEmpty()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Invalid OTP");
        }

        OtpToken otpToken = otpTokenOptional.get();

        if (otpToken.isExpired()) {
            otpTokenRepository.delete(otpToken);
            throw new ResponseStatusException(HttpStatus.GONE, "OTP expired");
        }

        Optional<User> userOptional = userRepository.findByEmail(request.getEmail());
        if (userOptional.isEmpty()) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "User not found");
        }

        User user = userOptional.get();
        user.setIsVerified(true);
        userRepository.save(user);

        otpTokenRepository.delete(otpToken);
    }

    public void resendOtp(String email) {
        Optional<User> userOptional = userRepository.findByEmail(email);

        if (userOptional.isEmpty()) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "User not found");
        }

        User user = userOptional.get();

        if (user.getIsVerified()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "User already verified");
        }

        // Check rate limiting (simple implementation)
        Optional<OtpToken> existingOtp = otpTokenRepository.findByEmail(email);
        if (existingOtp.isPresent()) {
            OtpToken otp = existingOtp.get();
            long minutesPassed = java.time.temporal.ChronoUnit.MINUTES.between(otp.getCreatedAt(), LocalDateTime.now());
            if (minutesPassed < 1) {
                throw new ResponseStatusException(HttpStatus.TOO_MANY_REQUESTS, "Too many requests. Please wait before requesting again.");
            }
        }

        generateAndSendOtp(email);
    }

    private void generateAndSendOtp(String email) {
        // Generate random 6-digit OTP
        String otp = String.format("%06d", new Random().nextInt(1000000));
        LocalDateTime expiresAt = LocalDateTime.now().plusMinutes(5);

        // Delete old OTP if exists
        otpTokenRepository.deleteByEmail(email);

        // Save new OTP
        OtpToken otpToken = new OtpToken(email, otp, expiresAt);
        otpTokenRepository.save(otpToken);

        // TODO: Send OTP via email
        System.out.println("OTP for " + email + " is: " + otp);
    }

    private void validateRegistrationRequest(RegisterRequest request) {
        // Name validation
        if (request.getName() == null || request.getName().length() < 2 || request.getName().length() > 50) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Name must be between 2 and 50 characters");
        }

        // Surname validation
        if (request.getSurname() == null || request.getSurname().length() < 2 || request.getSurname().length() > 50) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Surname must be between 2 and 50 characters");
        }

        // Phone validation
        if (request.getPhone() == null || !request.getPhone().matches("^\\d{12}$")) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Phone must be 12 digits");
        }

        // Email validation
        if (request.getEmail() == null || !request.getEmail().matches("^[A-Za-z0-9+_.-]+@(.+)$")) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Invalid email format");
        }

        // Password validation
        if (request.getPassword() == null || !isValidPassword(request.getPassword())) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, 
                    "Password must contain at least 8 characters, 1 uppercase, 1 lowercase, 1 digit, and 1 special character");
        }
    }

    private boolean isValidPassword(String password) {
        if (password.length() < 8) return false;
        boolean hasUpper = password.matches(".*[A-Z].*");
        boolean hasLower = password.matches(".*[a-z].*");
        boolean hasDigit = password.matches(".*\\d.*");
        boolean hasSpecial = password.matches(".*[!@#$%^&*()_+\\-=\\[\\]{};':\"\\\\|,.<>\\/?].*");
        return hasUpper && hasLower && hasDigit && hasSpecial;
    }
}
