package com.example.learningportal.service.impl;

import com.example.learningportal.dto.request.CourseRequestDTO;
import com.example.learningportal.dto.response.CourseResponseDTO;
import com.example.learningportal.exception.ResourceNotFoundException;
import com.example.learningportal.model.Course;
import com.example.learningportal.repository.CourseRepository;
import com.example.learningportal.service.CourseService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

// ACTIVITY 3: Returns DTOs, not entities
// ACTIVITY 4: Interface + Impl, constructor injection, @Transactional
// ACTIVITY 5: SLF4J logging
@Service
@RequiredArgsConstructor
@Slf4j
public class CourseServiceImpl implements CourseService {

    private final CourseRepository courseRepository;

    @Override
    @Transactional
    public CourseResponseDTO createCourse(CourseRequestDTO request) {
        log.info("Creating course: {}", request.getTitle());
        Course course = Course.builder()
                .title(request.getTitle())
                .description(request.getDescription())
                .instructor(request.getInstructor())
                .price(request.getPrice())
                .category(request.getCategory())
                .build();
        Course saved = courseRepository.save(course);
        log.info("Course created with id: {}", saved.getId());
        return mapToDTO(saved);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<CourseResponseDTO> getAllCourses(Pageable pageable) {
        log.debug("Fetching all courses - page: {}, size: {}", pageable.getPageNumber(), pageable.getPageSize());
        return courseRepository.findAll(pageable).map(this::mapToDTO);
    }

    @Override
    @Transactional(readOnly = true)
    public CourseResponseDTO getCourseById(Long id) {
        log.debug("Fetching course by id: {}", id);
        Course course = courseRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Course not found with id: " + id));
        return mapToDTO(course);
    }

    @Override
    @Transactional(readOnly = true)
    public List<CourseResponseDTO> getCoursesByInstructor(String instructor) {
        return courseRepository.findByInstructor(instructor)
                .stream().map(this::mapToDTO).collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public Page<CourseResponseDTO> getCoursesByCategory(String category, Pageable pageable) {
        return courseRepository.findByCategoryIgnoreCase(category, pageable).map(this::mapToDTO);
    }

    @Override
    @Transactional
    public CourseResponseDTO updateCourse(Long id, CourseRequestDTO request) {
        log.info("Updating course id: {}", id);
        Course course = courseRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Course not found with id: " + id));
        course.setTitle(request.getTitle());
        course.setDescription(request.getDescription());
        course.setInstructor(request.getInstructor());
        course.setPrice(request.getPrice());
        course.setCategory(request.getCategory());
        return mapToDTO(courseRepository.save(course));
    }

    @Override
    @Transactional
    public void deleteCourse(Long id) {
        log.info("Deleting course id: {}", id);
        if (!courseRepository.existsById(id)) {
            throw new ResourceNotFoundException("Course not found with id: " + id);
        }
        courseRepository.deleteById(id);
    }

    // ACTIVITY 3: Manual mapper - entity -> DTO
    // This keeps lazy-loaded fields from causing serialization errors
    private CourseResponseDTO mapToDTO(Course course) {
        return CourseResponseDTO.builder()
                .id(course.getId())
                .title(course.getTitle())
                .description(course.getDescription())
                .instructor(course.getInstructor())
                .price(course.getPrice())
                .category(course.getCategory())
                .build();
    }
}
