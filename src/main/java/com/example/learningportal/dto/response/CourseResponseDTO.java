package com.example.learningportal.dto.response;

import java.util.List;

import lombok.*;

// ACTIVITY 3: Response DTO - controller returns this, not the raw entity.
// This prevents lazy-load exceptions and keeps the API contract stable.
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class CourseResponseDTO {
    private Long id;
    private String title;
    private String description;
    private String instructor;
    private double price;
    private String category;
    private Integer availableSeats;
    private List<SectionResponseDTO> sections;
}
