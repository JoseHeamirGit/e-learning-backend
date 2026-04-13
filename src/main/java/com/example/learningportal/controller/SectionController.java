package com.example.learningportal.controller;

import com.example.learningportal.model.Section;
import com.example.learningportal.service.SectionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.example.learningportal.repository.SectionRepository;

@RestController
@RequestMapping("/elearn/sections")
public class SectionController {

    @Autowired
    private SectionService sectionService;

    @Autowired
    private SectionRepository sectionRepository;

    @PostMapping
    public Section addSection(@RequestBody Section section) {
        return sectionService.addSection(section);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Section> updateSection(@PathVariable Long id, @RequestBody Section updatedSection) {
    return sectionRepository.findById(id)
        .map(section -> {
            section.setTitle(updatedSection.getTitle());
            return ResponseEntity.ok(sectionRepository.save(section));
        })
        .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteSection(@PathVariable Long id) {
        sectionRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }


}

