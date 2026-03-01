package com.uacademy.demo.controller;

import com.uacademy.demo.service.ProfileService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/profile")
public class ProfileController {

    @Autowired
    private ProfileService profileService;

    @GetMapping
    public ResponseEntity<Object> getProfile(@RequestHeader("X-User-ID") Long userId) {
        Object profile = profileService.getProfile(userId);
        return ResponseEntity.ok(profile);
    }

    @PutMapping
    public ResponseEntity<String> updateProfile(@RequestHeader("X-User-ID") Long userId, @RequestBody Object updateRequest) {
        profileService.updateProfile(userId, updateRequest);
        return ResponseEntity.ok("{\"message\":\"Profile updated successfully\"}");
    }

    @DeleteMapping
    public ResponseEntity<String> deleteProfile(@RequestHeader("X-User-ID") Long userId) {
        profileService.deleteProfile(userId);
        return ResponseEntity.ok("{\"message\":\"Profile deleted successfully\"}");
    }
}
