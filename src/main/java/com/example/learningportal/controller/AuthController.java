package com.example.learningportal.controller;

import com.example.learningportal.dto.request.AuthRequestDTO;
import com.example.learningportal.dto.request.RegisterUserDTO;
import com.example.learningportal.dto.response.ApiResponse;
import com.example.learningportal.dto.response.AuthResponseDTO;
import com.example.learningportal.service.AuthService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/elearn/auth")
@RequiredArgsConstructor
@Tag(name = "Authentication", description = "Register and login endpoints")
public class AuthController {

    private final AuthService authService;

    @PostMapping("/register")
    @Operation(summary = "Register a new user")
    public ResponseEntity<ApiResponse<String>> register(@Valid @RequestBody RegisterUserDTO request) {
        // @Valid triggers validation annotations on RegisterUserDTO
        // If validation fails, GlobalExceptionHandler handles it automatically
        String result = authService.register(request);
        return ResponseEntity.ok(ApiResponse.success("Registration successful", result));
    }

    @PostMapping("/login")
    @Operation(summary = "Login and get JWT token")
    public ResponseEntity<ApiResponse<AuthResponseDTO>> login(@Valid @RequestBody AuthRequestDTO request) {
        AuthResponseDTO response = authService.login(request);
        return ResponseEntity.ok(ApiResponse.success("Login successful", response));
    }
}
