package com.example.learningportal.service;

import com.example.learningportal.dto.request.SectionRequestDTO;
import com.example.learningportal.dto.response.SectionResponseDTO;

import java.util.List;

public interface SectionService {
    SectionResponseDTO createSection(SectionRequestDTO request);
    List<SectionResponseDTO> getSectionsByCourse(Long courseId);
    SectionResponseDTO updateSection(Long id, SectionRequestDTO request);
    void deleteSection(Long id);
}
