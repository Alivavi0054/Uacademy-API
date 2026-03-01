package com.uacademy.demo.controller;

import com.uacademy.demo.dto.LoginRequest;
import com.uacademy.demo.dto.LoginResponse;
import com.uacademy.demo.dto.RegisterRequest;
import com.uacademy.demo.dto.RegisterResponse;
import com.uacademy.demo.dto.VerifyOtpRequest;
import com.uacademy.demo.service.AuthenticationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthenticationController {

    @Autowired
    private AuthenticationService authenticationService;

    @PostMapping("/login")
    public ResponseEntity<LoginResponse> login(@RequestBody LoginRequest request) {
        LoginResponse response = authenticationService.login(request);
        return ResponseEntity.ok(response);
    }

    @PostMapping("/register")
    public ResponseEntity<RegisterResponse> register(@RequestBody RegisterRequest request) {
        RegisterResponse response = authenticationService.register(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @PostMapping("/verify")
    public ResponseEntity<String> verifyOtp(@RequestBody VerifyOtpRequest request) {
        authenticationService.verifyOtp(request);
        return ResponseEntity.ok("{\"message\":\"Email verified successfully. You can now login.\"}");
    }

    @PostMapping("/resend-otp")
    public ResponseEntity<String> resendOtp(@RequestBody VerifyOtpRequest request) {
        authenticationService.resendOtp(request.getEmail());
        return ResponseEntity.ok("{\"message\":\"New verification code sent to your email.\"}");
    }
}
