package com.example.learningportal.service;

import com.example.learningportal.exception.BadRequestException;
import com.example.learningportal.model.Course;
import com.example.learningportal.model.User;
import com.example.learningportal.model.UserCourse;
import com.example.learningportal.model.Role;
import com.example.learningportal.repository.CourseRepository;
import com.example.learningportal.repository.UserCourseRepository;
import com.example.learningportal.repository.UserRepository;
import com.example.learningportal.service.impl.UserCourseServiceImpl;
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
class UserCourseServiceImplTest {

    @Mock private UserCourseRepository userCourseRepository;
    @Mock private UserRepository userRepository;
    @Mock private CourseRepository courseRepository;
    @InjectMocks private UserCourseServiceImpl userCourseService;

    private User user;
    private Course course;

    @BeforeEach
    void setUp() {
        user = User.builder().id(1L).username("Jose").email("jose@example.com").role(Role.STUDENT).build();
        course = Course.builder().id(1L).title("Spring Boot").instructor("Jane").price(999.0).build();
    }

    @Test
    @DisplayName("enrollStudent: should save enrollment when not already enrolled")
    void enroll_success() {
        when(userCourseRepository.existsByUserIdAndCourseId(1L, 1L)).thenReturn(false);
        when(userRepository.findById(1L)).thenReturn(Optional.of(user));
        when(courseRepository.findById(1L)).thenReturn(Optional.of(course));

        userCourseService.enrollStudent(1L, 1L);

        verify(userCourseRepository, times(1)).save(any(UserCourse.class));
    }

    @Test
    @DisplayName("enrollStudent: should throw BadRequestException on duplicate enrollment")
    void enroll_duplicate_throws() {
        when(userCourseRepository.existsByUserIdAndCourseId(1L, 1L)).thenReturn(true);

        assertThatThrownBy(() -> userCourseService.enrollStudent(1L, 1L))
                .isInstanceOf(BadRequestException.class)
                .hasMessageContaining("already enrolled");

        verify(userCourseRepository, never()).save(any());
    }
}
