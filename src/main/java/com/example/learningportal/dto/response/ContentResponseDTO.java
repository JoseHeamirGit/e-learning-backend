package com.example.learningportal.dto.response;

import lombok.*;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class ContentResponseDTO {
    private Long id;
    private String type;
    private String url;
    private Long sectionId;
}
