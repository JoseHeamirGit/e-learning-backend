package com.example.learningportal.dto.response;

import java.util.List;

import lombok.*;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class SectionResponseDTO {
    private Long id;
    private String title;
    private Long courseId;
    private List<ContentResponseDTO> contents; // Nested DTO for content items
}
