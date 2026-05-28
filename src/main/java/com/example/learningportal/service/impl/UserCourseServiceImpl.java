package com.example.learningportal.service.impl;

import com.example.learningportal.dto.response.UserCourseResponseDTO;
import com.example.learningportal.exception.BadRequestException;
import com.example.learningportal.exception.ResourceNotFoundException;
import com.example.learningportal.model.Course;
import com.example.learningportal.model.User;
import com.example.learningportal.model.UserCourse;
import com.example.learningportal.repository.CourseRepository;
import com.example.learningportal.repository.UserCourseRepository;
import com.example.learningportal.repository.UserRepository;
import com.example.learningportal.service.UserCourseService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j
public class UserCourseServiceImpl implements UserCourseService {

    private final UserCourseRepository userCourseRepository;
    private final UserRepository userRepository;
    private final CourseRepository courseRepository;

    @Override
    @Transactional
    public void enrollStudent(Long userId, Long courseId) {
        log.info("Enrolling user {} into course {}", userId, courseId);

        // Guard: prevent duplicate enrollment
        if (userCourseRepository.existsByUserIdAndCourseId(userId, courseId)) {
            throw new BadRequestException("User is already enrolled in this course");
        }

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User not found: " + userId));
        Course course = courseRepository.findById(courseId)
                .orElseThrow(() -> new ResourceNotFoundException("Course not found: " + courseId));

        UserCourse enrollment = UserCourse.builder()
                .user(user).course(course).progress(0).build();
        userCourseRepository.save(enrollment);
        log.info("Enrollment saved successfully");
    }

    @Override
    @Transactional(readOnly = true)
    public List<UserCourseResponseDTO> getCoursesByStudent(Long userId) {
        return userCourseRepository.findByUserId(userId)
                .stream().map(this::mapToDTO).collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public List<UserCourseResponseDTO> getStudentsByCourse(Long courseId) {
        return userCourseRepository.findByCourseId(courseId)
                .stream().map(this::mapToDTO).collect(Collectors.toList());
    }

    @Override
    @Transactional
    public void unenrollStudent(Long userId, Long courseId) {
        log.info("Unenrolling user {} from course {}", userId, courseId);
        UserCourse enrollment = userCourseRepository.findByUserIdAndCourseId(userId, courseId)
                .orElseThrow(() -> new ResourceNotFoundException("Enrollment not found"));
        userCourseRepository.delete(enrollment);
    }

    private UserCourseResponseDTO mapToDTO(UserCourse uc) {
        return UserCourseResponseDTO.builder()
                .id(uc.getId())
                .userId(uc.getUser().getId())
                .username(uc.getUser().getUsername())
                .courseId(uc.getCourse().getId())
                .courseTitle(uc.getCourse().getTitle())
                .progress(uc.getProgress())
                .build();
    }
}
