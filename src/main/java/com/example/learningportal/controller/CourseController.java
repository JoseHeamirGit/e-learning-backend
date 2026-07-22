package com.example.learningportal.controller;

import com.example.learningportal.dto.request.CourseRequestDTO;
import com.example.learningportal.dto.response.ApiResponse;
import com.example.learningportal.dto.response.CourseResponseDTO;
import com.example.learningportal.service.CourseService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

// ACTIVITY 3 FIX: Returns DTOs (CourseResponseDTO), NOT Course entity
// ACTIVITY 5: Pagination added to GET all courses
@RestController
@RequestMapping("/elearn/courses")
@RequiredArgsConstructor
@Tag(name = "Courses", description = "Course management")
public class CourseController {

    private final CourseService courseService;

    // GET /elearn/courses?page=0&size=10&sort=title,asc
    @GetMapping
    @Operation(summary = "Get all courses with pagination")
    public ResponseEntity<ApiResponse<Page<CourseResponseDTO>>> getAllCourses(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "id") String sortBy) {
        Pageable pageable = PageRequest.of(page, size, Sort.by(sortBy));
        return ResponseEntity.ok(ApiResponse.success("Courses fetched", courseService.getAllCourses(pageable)));
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get course by ID")
    public ResponseEntity<ApiResponse<CourseResponseDTO>> getCourseById(@PathVariable Long id) {
        return ResponseEntity.ok(ApiResponse.success("Course fetched", courseService.getCourseById(id)));
    }

    @GetMapping("/instructor/{instructor}")
    public ResponseEntity<ApiResponse<List<CourseResponseDTO>>> getCoursesByInstructor(@PathVariable String instructor) {
        return ResponseEntity.ok(ApiResponse.success("Courses fetched", courseService.getCoursesByInstructor(instructor)));
    }

    @GetMapping("/category/{category}")
    public ResponseEntity<ApiResponse<Page<CourseResponseDTO>>> getCoursesByCategory(
            @PathVariable String category,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        Pageable pageable = PageRequest.of(page, size);
        return ResponseEntity.ok(ApiResponse.success("Courses fetched", courseService.getCoursesByCategory(category, pageable)));
    }

    @PostMapping
    @Operation(summary = "Create a new course")
    public ResponseEntity<ApiResponse<CourseResponseDTO>> createCourse(@Valid @RequestBody CourseRequestDTO request) {
        CourseResponseDTO created = courseService.createCourse(request);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.success("Course created", created));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Update an existing course")
    public ResponseEntity<ApiResponse<CourseResponseDTO>> updateCourse(
            @PathVariable Long id,
            @Valid @RequestBody CourseRequestDTO request) {
        return ResponseEntity.ok(ApiResponse.success("Course updated", courseService.updateCourse(id, request)));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete a course")
    public ResponseEntity<ApiResponse<Void>> deleteCourse(@PathVariable Long id) {
        courseService.deleteCourse(id);
        return ResponseEntity.ok(ApiResponse.success("Course deleted", null));
    }

    @PostMapping("/{courseId}/book-seat")
    public ResponseEntity<ApiResponse<String>> bookSeat(
            @PathVariable Long courseId) {

        courseService.bookSeat(courseId);

        return ResponseEntity.ok(ApiResponse.success("Seat booked", null));
                
    }
}
