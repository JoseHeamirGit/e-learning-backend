package com.example.learningportal.service;

import com.example.learningportal.dto.request.ContentRequestDTO;
import com.example.learningportal.dto.response.ContentResponseDTO;

import java.util.List;

public interface ContentService {
    ContentResponseDTO addContent(ContentRequestDTO request);
    List<ContentResponseDTO> getContentBySection(Long sectionId);
    ContentResponseDTO updateContent(Long id, ContentRequestDTO request);
    void deleteContent(Long id);
}
