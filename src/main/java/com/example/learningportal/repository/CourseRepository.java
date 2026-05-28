package com.example.learningportal.repository;

import com.example.learningportal.model.Course;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface CourseRepository extends JpaRepository<Course, Long> {
    List<Course> findByInstructor(String instructor);
    // ACTIVITY 5: Pagination support - returns Page instead of List
    Page<Course> findAll(Pageable pageable);
    Page<Course> findByCategoryIgnoreCase(String category, Pageable pageable);
}
