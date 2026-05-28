package com.example.learningportal.dto.response;

import lombok.*;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class UserCourseResponseDTO {
    private Long id;
    private Long userId;
    private String username;
    private Long courseId;
    private String courseTitle;
    private int progress;
}
