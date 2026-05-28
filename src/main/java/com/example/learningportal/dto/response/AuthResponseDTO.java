package com.example.learningportal.dto.response;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter @Setter @AllArgsConstructor
public class AuthResponseDTO {
    private String token;
    private String role;
    private String email;
}
