package com.example.learningportal.service.impl;

import com.example.learningportal.dto.request.SectionRequestDTO;
import com.example.learningportal.dto.response.SectionResponseDTO;
import com.example.learningportal.exception.ResourceNotFoundException;
import com.example.learningportal.model.Course;
import com.example.learningportal.model.Section;
import com.example.learningportal.repository.CourseRepository;
import com.example.learningportal.repository.SectionRepository;
import com.example.learningportal.service.SectionService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j
public class SectionServiceImpl implements SectionService {

    private final SectionRepository sectionRepository;
    private final CourseRepository courseRepository;

    @Override
    @Transactional
    public SectionResponseDTO createSection(SectionRequestDTO request) {
        log.info("Creating section '{}' for course id: {}", request.getTitle(), request.getCourseId());
        Course course = courseRepository.findById(request.getCourseId())
                .orElseThrow(() -> new ResourceNotFoundException("Course not found with id: " + request.getCourseId()));
        Section section = Section.builder()
                .title(request.getTitle())
                .course(course)
                .build();
        return mapToDTO(sectionRepository.save(section));
    }

    @Override
    @Transactional(readOnly = true)
    public List<SectionResponseDTO> getSectionsByCourse(Long courseId) {
        return sectionRepository.findByCourseId(courseId)
                .stream().map(this::mapToDTO).collect(Collectors.toList());
    }

    @Override
    @Transactional
    public SectionResponseDTO updateSection(Long id, SectionRequestDTO request) {
        Section section = sectionRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Section not found with id: " + id));
        section.setTitle(request.getTitle());
        return mapToDTO(sectionRepository.save(section));
    }

    @Override
    @Transactional
    public void deleteSection(Long id) {
        if (!sectionRepository.existsById(id)) {
            throw new ResourceNotFoundException("Section not found with id: " + id);
        }
        sectionRepository.deleteById(id);
    }

    private SectionResponseDTO mapToDTO(Section s) {
        return SectionResponseDTO.builder()
                .id(s.getId())
                .title(s.getTitle())
                .courseId(s.getCourse().getId())
                .build();
    }
}
