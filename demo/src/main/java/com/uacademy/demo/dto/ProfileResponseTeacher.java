package com.uacademy.demo.dto;

public class ProfileResponseTeacher {
    private Long id;
    private String name;
    private String surname;
    private String phone;
    private String email;
    private String title;
    private String description;
    private String profile_picture_url;
    private Double average_rating;
    private Integer total_reviews;
    private Integer student_count;

    public ProfileResponseTeacher() {}

    public ProfileResponseTeacher(Long id, String name, String surname, String phone, String email, 
                                  String title, String description, String profile_picture_url,
                                  Double average_rating, Integer total_reviews, Integer student_count) {
        this.id = id;
        this.name = name;
        this.surname = surname;
        this.phone = phone;
        this.email = email;
        this.title = title;
        this.description = description;
        this.profile_picture_url = profile_picture_url;
        this.average_rating = average_rating;
        this.total_reviews = total_reviews;
        this.student_count = student_count;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getSurname() {
        return surname;
    }

    public void setSurname(String surname) {
        this.surname = surname;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getProfile_picture_url() {
        return profile_picture_url;
    }

    public void setProfile_picture_url(String profile_picture_url) {
        this.profile_picture_url = profile_picture_url;
    }

    public Double getAverage_rating() {
        return average_rating;
    }

    public void setAverage_rating(Double average_rating) {
        this.average_rating = average_rating;
    }

    public Integer getTotal_reviews() {
        return total_reviews;
    }

    public void setTotal_reviews(Integer total_reviews) {
        this.total_reviews = total_reviews;
    }

    public Integer getStudent_count() {
        return student_count;
    }

    public void setStudent_count(Integer student_count) {
        this.student_count = student_count;
    }
}
