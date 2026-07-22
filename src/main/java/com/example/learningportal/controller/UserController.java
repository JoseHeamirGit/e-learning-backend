package com.example.learningportal.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.learningportal.dto.response.ApiResponse;
import com.example.learningportal.dto.response.UserResponseDTO;
import com.example.learningportal.exception.BadRequestException;
import com.example.learningportal.service.UserService;

import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.extern.slf4j.Slf4j;

@RestController
@RequestMapping("/elearn/users")
@Tag(name = "Users", description = "User management")
@Slf4j
public class UserController {
    private final UserService userService;
    
    public UserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<UserResponseDTO>>> getUsersByRole(@RequestParam("role") String role) {
        if(role == null || role.isEmpty()) {
            throw new BadRequestException("Role parameter is required");
        }
        if(!role.equalsIgnoreCase("STUDENT") && !role.equalsIgnoreCase("INSTRUCTOR") && !role.equalsIgnoreCase("ADMIN")) {
            throw new BadRequestException("Invalid role. Must be STUDENT, INSTRUCTOR, or ADMIN");
        }
        return ResponseEntity.ok(ApiResponse.success("Users fetched", userService.getUsersByRole(role)));
    }
}
