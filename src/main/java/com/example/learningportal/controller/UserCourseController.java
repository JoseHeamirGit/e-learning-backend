package com.example.learningportal.controller;

import com.example.learningportal.model.UserCourse;
import com.example.learningportal.service.UserCourseService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/elearn/user-courses")
public class UserCourseController {

    @Autowired
    private UserCourseService userCourseService;

    // Register student to course
    @PostMapping("/register")
    public ResponseEntity<String> registerStudentToCourse(
            @RequestParam Long userId, @RequestParam Long courseId) {
        userCourseService.registerStudentToCourse(userId, courseId);
        return ResponseEntity.ok("Student registered successfully!");
    }

    //  Get courses registered by student
    @GetMapping("/student/{userId}")
    public List<UserCourse> getCoursesByStudent(@PathVariable Long userId) {
        return userCourseService.getCoursesByStudent(userId);
    }

    //  Get students by course with progress
    @GetMapping("/course/{courseId}")
    public List<UserCourse> getStudentsByCourse(@PathVariable Long courseId) {
        return userCourseService.getStudentsByCourse(courseId);
    }

    // Unenroll student from a course
    @DeleteMapping("/unenroll/{courseId}/{studentId}")
    public ResponseEntity<String> unenrollFromCourse(
            @PathVariable Long courseId, @PathVariable Long studentId) {
        userCourseService.unenrollStudentFromCourse(studentId, courseId);
        return ResponseEntity.ok("Student unenrolled successfully!");
    }
}
