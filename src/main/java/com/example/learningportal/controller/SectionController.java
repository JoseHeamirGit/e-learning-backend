package com.example.learningportal.controller;

import com.example.learningportal.dto.request.SectionRequestDTO;
import com.example.learningportal.dto.response.ApiResponse;
import com.example.learningportal.dto.response.SectionResponseDTO;
import com.example.learningportal.service.SectionService;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

// ACTIVITY 3 FIX: Repository removed from controller - only SectionService used here
@RestController
@RequestMapping("/elearn/sections")
@RequiredArgsConstructor
@Tag(name = "Sections", description = "Course section management")
public class SectionController {

    private final SectionService sectionService;

    @PostMapping
    public ResponseEntity<ApiResponse<SectionResponseDTO>> createSection(@Valid @RequestBody SectionRequestDTO request) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.success("Section created", sectionService.createSection(request)));
    }

    @GetMapping("/course/{courseId}")
    public ResponseEntity<ApiResponse<List<SectionResponseDTO>>> getSectionsByCourse(@PathVariable Long courseId) {
        return ResponseEntity.ok(ApiResponse.success("Sections fetched", sectionService.getSectionsByCourse(courseId)));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<SectionResponseDTO>> updateSection(
            @PathVariable Long id,
            @Valid @RequestBody SectionRequestDTO request) {
        return ResponseEntity.ok(ApiResponse.success("Section updated", sectionService.updateSection(id, request)));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> deleteSection(@PathVariable Long id) {
        sectionService.deleteSection(id);
        return ResponseEntity.ok(ApiResponse.success("Section deleted", null));
    }
}
