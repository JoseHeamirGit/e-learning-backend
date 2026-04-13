package com.example.learningportal.service;


import com.example.learningportal.model.Content;
import com.example.learningportal.repository.ContentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ContentService {

    @Autowired
    private ContentRepository contentRepository;

    public Content addContent(Content content) {
        return contentRepository.save(content);
    }
}

