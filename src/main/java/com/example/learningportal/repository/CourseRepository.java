package com.example.learningportal.repository;

import com.example.learningportal.model.Course;

import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;
import java.util.Optional;

public interface CourseRepository extends JpaRepository<Course, Long> {

    @EntityGraph(attributePaths = {
            "sections",
            "sections.contents"
    })
    Optional<Course> findWithSectionsAndContentsById(Long id);
    List<Course> findByInstructor(String instructor);
    // ACTIVITY 5: Pagination support - returns Page instead of List
    Page<Course> findAll(Pageable pageable);
    Page<Course> findByCategoryIgnoreCase(String category, Pageable pageable);
}
