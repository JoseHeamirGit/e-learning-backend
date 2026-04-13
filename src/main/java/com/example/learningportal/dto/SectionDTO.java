package com.example.learningportal.dto;

import java.util.List;

public class SectionDTO {
    private Long id;
    private String title;
    private List<ContentDTO> contents;

    // Getters and Setters
    public SectionDTO(Long id, String title, List<ContentDTO> contents) {
        this.id = id;
        this.title = title;
        this.contents = contents;
    }

    // Getters and setters (if not already present)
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

    public List<ContentDTO> getContents() {
        return contents;
    }

    public void setContents(List<ContentDTO> contents) {
        this.contents = contents;
    }
}