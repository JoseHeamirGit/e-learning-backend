package com.example.learningportal.service;

import com.example.learningportal.dto.request.CourseRequestDTO;
import com.example.learningportal.dto.response.CourseResponseDTO;
import com.example.learningportal.exception.ResourceNotFoundException;
import com.example.learningportal.model.Course;
import com.example.learningportal.repository.CourseRepository;
import com.example.learningportal.service.impl.CourseServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.assertj.core.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class CourseServiceImplTest {

    @Mock private CourseRepository courseRepository;
    @InjectMocks private CourseServiceImpl courseService;

    private Course course;
    private CourseRequestDTO requestDTO;

    @BeforeEach
    void setUp() {
        course = Course.builder()
                .id(1L).title("Spring Boot").description("Learn SB")
                .instructor("Jose").price(999.0).category("Java")
                .build();

        requestDTO = new CourseRequestDTO();
        requestDTO.setTitle("Spring Boot");
        requestDTO.setDescription("Learn SB");
        requestDTO.setInstructor("Jose");
        requestDTO.setPrice(999.0);
        requestDTO.setCategory("Java");
    }

    @Test
    @DisplayName("createCourse: should return DTO after saving")
    void createCourse_success() {
        when(courseRepository.save(any(Course.class))).thenReturn(course);

        CourseResponseDTO result = courseService.createCourse(requestDTO);

        assertThat(result.getTitle()).isEqualTo("Spring Boot");
        assertThat(result.getInstructor()).isEqualTo("Jose");
        verify(courseRepository, times(1)).save(any(Course.class));
    }

    @Test
    @DisplayName("getCourseById: should return DTO when course exists")
    void getCourseById_found() {
        when(courseRepository.findWithSectionsAndContentsById(1L)).thenReturn(Optional.of(course));

        CourseResponseDTO result = courseService.getCourseById(1L);

        assertThat(result.getId()).isEqualTo(1L);
        assertThat(result.getTitle()).isEqualTo("Spring Boot");
    }

    @Test
    @DisplayName("getCourseById: should throw ResourceNotFoundException when not found")
    void getCourseById_notFound_throws() {
        when(courseRepository.findWithSectionsAndContentsById(99L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> courseService.getCourseById(99L))
                .isInstanceOf(ResourceNotFoundException.class)
                .hasMessageContaining("Course not found with id: 99");
    }

    @Test
    @DisplayName("deleteCourse: should call deleteById when course exists")
    void deleteCourse_success() {
        when(courseRepository.existsById(1L)).thenReturn(true);

        courseService.deleteCourse(1L);

        verify(courseRepository, times(1)).deleteById(1L);
    }

    @Test
    @DisplayName("deleteCourse: should throw when course not found")
    void deleteCourse_notFound_throws() {
        when(courseRepository.existsById(99L)).thenReturn(false);

        assertThatThrownBy(() -> courseService.deleteCourse(99L))
                .isInstanceOf(ResourceNotFoundException.class);
    }
}
