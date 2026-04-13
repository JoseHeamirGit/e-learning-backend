package com.example.learningportal.repository;

import com.example.learningportal.model.UserContentProgress;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface UserContentProgressRepository extends JpaRepository<UserContentProgress, Long> {

    List<UserContentProgress> findByUserIdAndContent_Section_Course_Id(Long userId, Long courseId);
    
    Optional<UserContentProgress> findByUserIdAndContentId(Long userId, Long contentId);
}
