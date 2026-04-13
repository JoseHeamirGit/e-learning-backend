package com.example.learningportal.service;


import com.example.learningportal.model.Section;
import com.example.learningportal.repository.SectionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class SectionService {

    @Autowired
    private SectionRepository sectionRepository;

    public Section addSection(Section section) {
        return sectionRepository.save(section);
    }
}

