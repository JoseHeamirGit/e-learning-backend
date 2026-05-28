package com.example.learningportal.service;

import com.example.learningportal.dto.response.ProgressResponseDTO;

import java.util.List;

public interface UserContentProgressService {
    void markAsCompleted(Long userId, Long contentId);
    List<ProgressResponseDTO> getProgressByCourse(Long userId, Long courseId);
}
