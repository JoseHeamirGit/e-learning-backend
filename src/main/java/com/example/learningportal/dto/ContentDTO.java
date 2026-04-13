package com.example.learningportal.dto;

public class ContentDTO {
    private Long id;
    private String type;
    private String url;
    private Boolean completed;

    // Getters and Setters

    public ContentDTO(Long id, String type, String url, boolean isCompleted) {
        this.id = id;
        this.type = type;
        this.url = url;
        this.completed = isCompleted;
    }
}