package com.example.learningportal.controller;

import com.example.learningportal.model.Content;
import com.example.learningportal.service.ContentService;
import com.example.learningportal.repository.ContentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("elearn/contents")
public class ContentController {

    @Autowired
    private ContentService contentService;

    @Autowired
    private ContentRepository contentRepository;

    @PostMapping
    public Content addContent(@RequestBody Content content) {
        return contentService.addContent(content);
    }
    @PutMapping("/{id}")
    public ResponseEntity<Content> updateContent(@PathVariable Long id, @RequestBody Content updatedContent) {
        return contentRepository.findById(id)
            .map(content -> {
                content.setType(updatedContent.getType());
                content.setUrl(updatedContent.getUrl());
                return ResponseEntity.ok(contentRepository.save(content));
            })
            .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteContent(@PathVariable Long id) {
        contentRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }


}

