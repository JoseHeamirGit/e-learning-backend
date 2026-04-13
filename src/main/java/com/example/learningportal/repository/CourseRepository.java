package com.example.learningportal.repository;

import com.example.learningportal.model.Course;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface CourseRepository extends JpaRepository<Course, Long> {
    List<Course> findByInstructor(String instructor); // Get courses by instructor
    Optional<Course> findById(Long id); // Get courses by id
}

