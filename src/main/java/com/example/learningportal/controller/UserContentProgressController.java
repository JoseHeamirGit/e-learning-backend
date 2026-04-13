package com.example.learningportal.controller;

import com.example.learningportal.model.UserContentProgress;
import com.example.learningportal.service.UserContentProgressService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/elearn/progress")
public class UserContentProgressController {

    private final UserContentProgressService progressService;

    public UserContentProgressController(UserContentProgressService progressService) {
        this.progressService = progressService;
    }

    // API to mark content as completed
    @PostMapping("/complete")
    public ResponseEntity<String> markContentAsCompleted(
            @RequestParam Long userId,
            @RequestParam Long contentId) {
        
        progressService.markContentAsCompleted(userId, contentId);
        return ResponseEntity.ok("Content marked as completed.");
    }

    // API to fetch course progress
    @GetMapping("/{userId}/{courseId}")
    public ResponseEntity<List<UserContentProgress>> getProgress(
            @PathVariable Long userId,
            @PathVariable Long courseId) {

        List<UserContentProgress> progressList = progressService.getUserProgressByCourse(userId, courseId);
        return ResponseEntity.ok(progressList);
    }
}
