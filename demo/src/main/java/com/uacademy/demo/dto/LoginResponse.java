package com.uacademy.demo.dto;

public class LoginResponse {
    private Long id;
    private String email;
    private String userType;
    private String token;
    private Double balance;

    public LoginResponse() {}

    public LoginResponse(Long id, String email, String userType, String token, Double balance) {
        this.id = id;
        this.email = email;
        this.userType = userType;
        this.token = token;
        this.balance = balance;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getUserType() {
        return userType;
    }

    public void setUserType(String userType) {
        this.userType = userType;
    }

    public String getToken() {
        return token;
    }

    public void setToken(String token) {
        this.token = token;
    }

    public Double getBalance() {
        return balance;
    }

    public void setBalance(Double balance) {
        this.balance = balance;
    }
}
