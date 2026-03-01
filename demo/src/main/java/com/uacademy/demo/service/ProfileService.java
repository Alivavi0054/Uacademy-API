package com.uacademy.demo.service;

import com.uacademy.demo.dto.ProfileResponseStudent;
import com.uacademy.demo.dto.ProfileResponseTeacher;
import com.uacademy.demo.entity.User;
import com.uacademy.demo.entity.UserType;
import com.uacademy.demo.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDate;
import java.util.Optional;

@Service
public class ProfileService {

    @Autowired
    private UserRepository userRepository;

    public Object getProfile(Long userId) {
        Optional<User> userOptional = userRepository.findById(userId);
        if (userOptional.isEmpty()) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "User not found");
        }

        User user = userOptional.get();

        if (user.getUserType() == UserType.STUDENT) {
            return new ProfileResponseStudent(
                    user.getId(),
                    user.getName(),
                    user.getSurname(),
                    user.getPhone(),
                    user.getEmail(),
                    user.getBalance()
            );
        } else {
            return new ProfileResponseTeacher(
                    user.getId(),
                    user.getName(),
                    user.getSurname(),
                    user.getPhone(),
                    user.getEmail(),
                    user.getTitle(),
                    user.getDescription(),
                    user.getProfilePictureUrl(),
                    user.getAverageRating(),
                    user.getTotalReviews(),
                    user.getStudentCount()
            );
        }
    }

    public void updateProfile(Long userId, Object updateRequest) {
        Optional<User> userOptional = userRepository.findById(userId);
        if (userOptional.isEmpty()) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "User not found");
        }

        User user = userOptional.get();

        if (user.getUserType() == UserType.STUDENT) {
            updateStudentProfile(user, updateRequest);
        } else {
            updateTeacherProfile(user, updateRequest);
        }

        userRepository.save(user);
    }

    public void deleteProfile(Long userId) {
        Optional<User> userOptional = userRepository.findById(userId);
        if (userOptional.isEmpty()) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "User not found");
        }

        userRepository.deleteById(userId);
    }

    private void updateStudentProfile(User user, Object updateRequest) {
        // This would be a student profile update request
        // Implementation depends on your DTO structure
    }

    private void updateTeacherProfile(User user, Object updateRequest) {
        // This would be a teacher profile update request
        // Implementation depends on your DTO structure
    }
}
