package com.example.learningportal.service;

import com.example.learningportal.dto.response.UserCourseResponseDTO;

import java.util.List;

public interface UserCourseService {
    void enrollStudent(Long userId, Long courseId);
    List<UserCourseResponseDTO> getCoursesByStudent(Long userId);
    List<UserCourseResponseDTO> getStudentsByCourse(Long courseId);
    void unenrollStudent(Long userId, Long courseId);
}
