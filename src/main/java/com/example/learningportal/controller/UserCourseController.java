package com.example.learningportal.controller;

import com.example.learningportal.dto.response.ApiResponse;
import com.example.learningportal.dto.response.UserCourseResponseDTO;
import com.example.learningportal.service.UserCourseService;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/elearn/enrollments")
@RequiredArgsConstructor
@Tag(name = "Enrollments", description = "Student course enrollment")
public class UserCourseController {

    private final UserCourseService userCourseService;

    @PostMapping
    public ResponseEntity<ApiResponse<Void>> enroll(
            @RequestParam Long userId,
            @RequestParam Long courseId) {
        userCourseService.enrollStudent(userId, courseId);
        return ResponseEntity.ok(ApiResponse.success("Student enrolled successfully", null));
    }

    @GetMapping("/student/{userId}")
    public ResponseEntity<ApiResponse<List<UserCourseResponseDTO>>> getCoursesByStudent(@PathVariable Long userId) {
        return ResponseEntity.ok(ApiResponse.success("Courses fetched", userCourseService.getCoursesByStudent(userId)));
    }

    @GetMapping("/course/{courseId}")
    public ResponseEntity<ApiResponse<List<UserCourseResponseDTO>>> getStudentsByCourse(@PathVariable Long courseId) {
        return ResponseEntity.ok(ApiResponse.success("Students fetched", userCourseService.getStudentsByCourse(courseId)));
    }

    @DeleteMapping
    public ResponseEntity<ApiResponse<Void>> unenroll(
            @RequestParam Long userId,
            @RequestParam Long courseId) {
        userCourseService.unenrollStudent(userId, courseId);
        return ResponseEntity.ok(ApiResponse.success("Student unenrolled successfully", null));
    }
}
