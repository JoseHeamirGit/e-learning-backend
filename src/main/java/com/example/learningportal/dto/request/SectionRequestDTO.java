package com.example.learningportal.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter @Setter
public class SectionRequestDTO {

    @NotBlank(message = "Section title is required")
    private String title;

    @NotNull(message = "Course ID is required")
    private Long courseId;
}
