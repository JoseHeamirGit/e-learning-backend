package com.example.learningportal.dto.response;

import lombok.*;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class ProgressResponseDTO {
    private Long contentId;
    private String contentType;
    private String contentUrl;
    private boolean completed;
}
