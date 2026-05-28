package com.example.learningportal.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter @Setter
public class ContentRequestDTO {

    @NotBlank(message = "Content type is required (e.g. VIDEO, PDF)")
    private String type;

    @NotBlank(message = "Content URL is required")
    private String url;

    @NotNull(message = "Section ID is required")
    private Long sectionId;
}
