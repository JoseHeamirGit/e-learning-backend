package com.example.learningportal.controller;

import com.example.learningportal.dto.AuthRequest;
import com.example.learningportal.dto.AuthResponse;
import com.example.learningportal.model.User;
import com.example.learningportal.service.AuthService;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;

import io.swagger.v3.oas.annotations.Operation;

@RestController
@RequestMapping("/elearn/auth")
public class AuthController {
    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/register")
    @Operation(summary = "User Registration")
    public String register(@RequestBody User user) {
        return authService.register(user);
    }

    @PostMapping("/login")
    public AuthResponse login(@RequestBody AuthRequest request) {
        return authService.login(request);
    }

    @PutMapping("profile/update")
    public String updateUserProfile(@RequestBody User user) {
        return authService.updateUserProfile(user);
    }   
        
    
}