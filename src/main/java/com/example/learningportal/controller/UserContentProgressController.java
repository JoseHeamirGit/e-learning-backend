package com.example.learningportal.controller;

import com.example.learningportal.dto.response.ApiResponse;
import com.example.learningportal.dto.response.ProgressResponseDTO;
import com.example.learningportal.service.UserContentProgressService;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/elearn/progress")
@RequiredArgsConstructor
@Tag(name = "Progress", description = "Track content completion progress")
public class UserContentProgressController {

    private final UserContentProgressService progressService;

    @PostMapping("/complete")
    public ResponseEntity<ApiResponse<Void>> markAsCompleted(
            @RequestParam Long userId,
            @RequestParam Long contentId) {
        progressService.markAsCompleted(userId, contentId);
        return ResponseEntity.ok(ApiResponse.success("Content marked as completed", null));
    }

    @GetMapping("/{userId}/{courseId}")
    public ResponseEntity<ApiResponse<List<ProgressResponseDTO>>> getProgress(
            @PathVariable Long userId,
            @PathVariable Long courseId) {
        return ResponseEntity.ok(ApiResponse.success("Progress fetched", progressService.getProgressByCourse(userId, courseId)));
    }
}
