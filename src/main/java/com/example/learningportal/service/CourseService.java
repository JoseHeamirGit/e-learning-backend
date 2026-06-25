package com.example.learningportal.service;

import com.example.learningportal.dto.request.CourseRequestDTO;
import com.example.learningportal.dto.response.CourseResponseDTO;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface CourseService {
    CourseResponseDTO createCourse(CourseRequestDTO request);
    Page<CourseResponseDTO> getAllCourses(Pageable pageable);
    CourseResponseDTO getCourseById(Long id);
    List<CourseResponseDTO> getCoursesByInstructor(String instructor);
    Page<CourseResponseDTO> getCoursesByCategory(String category, Pageable pageable);
    CourseResponseDTO updateCourse(Long id, CourseRequestDTO request);
    void deleteCourse(Long id);
    void bookSeat(Long courseId);
}
