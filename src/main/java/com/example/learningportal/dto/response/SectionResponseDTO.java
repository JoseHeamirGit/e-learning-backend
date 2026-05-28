package com.example.learningportal.dto.response;

import lombok.*;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class SectionResponseDTO {
    private Long id;
    private String title;
    private Long courseId;
}
