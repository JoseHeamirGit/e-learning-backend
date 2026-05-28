package com.example.learningportal.controller;

import com.example.learningportal.dto.response.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/elearn/instructor")
@Tag(name = "Instructor", description = "Instructor-only endpoints")
public class InstructorController {

    // This endpoint is protected by .hasRole("INSTRUCTOR") in SecurityConfig
    @GetMapping("/dashboard")
    public ResponseEntity<ApiResponse<String>> instructorDashboard() {
        return ResponseEntity.ok(ApiResponse.success("Welcome", "Instructor Dashboard - access granted"));
    }
}
