package com.uacademy.demo.dto;

public class RegisterResponse {
    private String message;
    private String userType;
    private Boolean isVerified;

    public RegisterResponse() {}

    public RegisterResponse(String message, String userType, Boolean isVerified) {
        this.message = message;
        this.userType = userType;
        this.isVerified = isVerified;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public String getUserType() {
        return userType;
    }

    public void setUserType(String userType) {
        this.userType = userType;
    }

    public Boolean getIsVerified() {
        return isVerified;
    }

    public void setIsVerified(Boolean isVerified) {
        this.isVerified = isVerified;
    }
}
