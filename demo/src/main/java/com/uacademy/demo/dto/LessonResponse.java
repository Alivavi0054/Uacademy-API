package com.uacademy.demo.dto;

public class LessonResponse {
    private Long id;
    private String title;
    private String description;
    private String video_link;
    private String thumbnail_link;
    private Long playlistId;
    private Double average_rating;
    private Integer total_reviews;

    public LessonResponse() {}

    public LessonResponse(Long id, String title, String description, String video_link, 
                         Long playlistId, Double average_rating, Integer total_reviews) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.video_link = video_link;
        this.playlistId = playlistId;
        this.average_rating = average_rating;
        this.total_reviews = total_reviews;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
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

    public String getVideo_link() {
        return video_link;
    }

    public void setVideo_link(String video_link) {
        this.video_link = video_link;
    }

    public String getThumbnail_link() {
        return thumbnail_link;
    }

    public void setThumbnail_link(String thumbnail_link) {
        this.thumbnail_link = thumbnail_link;
    }

    public Long getPlaylistId() {
        return playlistId;
    }

    public void setPlaylistId(Long playlistId) {
        this.playlistId = playlistId;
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
}
