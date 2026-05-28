package com.example.learningportal.repository;

import com.example.learningportal.model.Content;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ContentRepository extends JpaRepository<Content, Long> {
    List<Content> findBySectionId(Long sectionId);
}
