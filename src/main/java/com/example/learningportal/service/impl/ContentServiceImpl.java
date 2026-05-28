package com.example.learningportal.service.impl;

import com.example.learningportal.dto.request.ContentRequestDTO;
import com.example.learningportal.dto.response.ContentResponseDTO;
import com.example.learningportal.exception.ResourceNotFoundException;
import com.example.learningportal.model.Content;
import com.example.learningportal.model.Section;
import com.example.learningportal.repository.ContentRepository;
import com.example.learningportal.repository.SectionRepository;
import com.example.learningportal.service.ContentService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j
public class ContentServiceImpl implements ContentService {

    private final ContentRepository contentRepository;
    private final SectionRepository sectionRepository;

    @Override
    @Transactional
    public ContentResponseDTO addContent(ContentRequestDTO request) {
        log.info("Adding content to section id: {}", request.getSectionId());
        Section section = sectionRepository.findById(request.getSectionId())
                .orElseThrow(() -> new ResourceNotFoundException("Section not found with id: " + request.getSectionId()));
        Content content = Content.builder()
                .type(request.getType())
                .url(request.getUrl())
                .section(section)
                .build();
        return mapToDTO(contentRepository.save(content));
    }

    @Override
    @Transactional(readOnly = true)
    public List<ContentResponseDTO> getContentBySection(Long sectionId) {
        return contentRepository.findBySectionId(sectionId)
                .stream().map(this::mapToDTO).collect(Collectors.toList());
    }

    @Override
    @Transactional
    public ContentResponseDTO updateContent(Long id, ContentRequestDTO request) {
        Content content = contentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Content not found with id: " + id));
        content.setType(request.getType());
        content.setUrl(request.getUrl());
        return mapToDTO(contentRepository.save(content));
    }

    @Override
    @Transactional
    public void deleteContent(Long id) {
        if (!contentRepository.existsById(id)) {
            throw new ResourceNotFoundException("Content not found with id: " + id);
        }
        contentRepository.deleteById(id);
    }

    private ContentResponseDTO mapToDTO(Content c) {
        return ContentResponseDTO.builder()
                .id(c.getId())
                .type(c.getType())
                .url(c.getUrl())
                .sectionId(c.getSection().getId())
                .build();
    }
}
