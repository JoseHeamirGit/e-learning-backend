package com.example.learningportal.service.impl;

import com.example.learningportal.dto.request.CourseRequestDTO;
import com.example.learningportal.dto.response.ContentResponseDTO;
import com.example.learningportal.dto.response.CourseResponseDTO;
import com.example.learningportal.dto.response.SectionResponseDTO;
import com.example.learningportal.exception.BadRequestException;
import com.example.learningportal.exception.ResourceNotFoundException;
import com.example.learningportal.model.Content;
import com.example.learningportal.model.Course;
import com.example.learningportal.model.Section;
import com.example.learningportal.repository.CourseRepository;
import com.example.learningportal.service.CourseService;

import java.util.Collections;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;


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
                .availableSeats(request.getAvailableSeats() == null ? 0 : request.getAvailableSeats())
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
    // @Cacheable(value = "courses", key = "#id")
    public CourseResponseDTO getCourseById(Long id) {
        log.debug("Fetching course by id: {}", id);
        Course course = courseRepository.findWithSectionsAndContentsById(id)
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
    @CachePut(
        value = "courses",
        key = "#id"
    )
    public CourseResponseDTO updateCourse(Long id, CourseRequestDTO request) {
        log.info("Updating course id: {}", id);
        Course course = courseRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Course not found with id: " + id));
        course.setTitle(request.getTitle());
        course.setDescription(request.getDescription());
        course.setInstructor(request.getInstructor());
        course.setPrice(request.getPrice());
        course.setCategory(request.getCategory());
        course.setAvailableSeats(request.getAvailableSeats() == null ? 0 : request.getAvailableSeats());
        return mapToDTO(courseRepository.save(course));
    }

    @Override
    @Transactional
    @CacheEvict(
        value = "courses",
        key = "#id"
    )
    public void deleteCourse(Long id) {
        log.info("Deleting course id: {}", id);
        if (!courseRepository.existsById(id)) {
            throw new ResourceNotFoundException("Course not found with id: " + id);
        }
        courseRepository.deleteById(id);
    }

    @Override
    @Transactional
    public void bookSeat(Long courseId) {

        Course course =
                courseRepository.findById(courseId)
                        .orElseThrow(() -> new ResourceNotFoundException("Course not found with id: " + courseId));

        if (course.getAvailableSeats() == null || course.getAvailableSeats() <= 0) {
            throw new BadRequestException("No seats available");
        }

        course.setAvailableSeats(
                course.getAvailableSeats() - 1);

        courseRepository.save(course);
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
                .availableSeats(course.getAvailableSeats())
                .sections(course.getSections() == null ? Collections.emptyList() : course.getSections().stream().map(this::mapSectionToDTO).collect(Collectors.toList()))
                .build();
    }

    private SectionResponseDTO mapSectionToDTO(Section section) {
        return SectionResponseDTO.builder()
                .id(section.getId())
                .title(section.getTitle())
                .courseId(section.getCourse().getId())
                .contents(section.getContents() == null ? Collections.emptyList() : section.getContents().stream().map(this::mapContentToDTO).collect(Collectors.toList()))
                .build();
    }

    private ContentResponseDTO mapContentToDTO(Content content) {
        return ContentResponseDTO.builder()
                .id(content.getId())                
                .type(content.getType())
                .url(content.getUrl())
                .sectionId(content.getSection() == null ? null : content.getSection().getId())
                .build();
    }


}
