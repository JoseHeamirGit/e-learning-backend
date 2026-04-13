package com.example.learningportal.service;

import com.example.learningportal.model.Content;
import com.example.learningportal.model.User;
import com.example.learningportal.model.UserContentProgress;
import com.example.learningportal.repository.ContentRepository;
import com.example.learningportal.repository.UserContentProgressRepository;
import com.example.learningportal.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UserContentProgressService {

    private final UserContentProgressRepository progressRepository;
    private final UserRepository userRepository;
    private final ContentRepository contentRepository;

    public UserContentProgressService(UserContentProgressRepository progressRepository,
                                      UserRepository userRepository,
                                      ContentRepository contentRepository) {
        this.progressRepository = progressRepository;
        this.userRepository = userRepository;
        this.contentRepository = contentRepository;
    }

    // Insert or Update Progress
    public void markContentAsCompleted(Long userId, Long contentId) {
        Optional<UserContentProgress> existingProgress = progressRepository.findByUserIdAndContentId(userId, contentId);

        if (existingProgress.isPresent()) {
            // Update existing progress
            UserContentProgress progress = existingProgress.get();
            progress.setCompleted(true);
            progressRepository.save(progress);
        } else {
            // Insert new progress
            User user = userRepository.findById(userId)
                    .orElseThrow(() -> new RuntimeException("User not found"));
            
            Content content = contentRepository.findById(contentId)
                    .orElseThrow(() -> new RuntimeException("Content not found"));

            UserContentProgress newProgress = new UserContentProgress();
            newProgress.setUser(user);
            newProgress.setContent(content);
            newProgress.setCompleted(true);
            
            progressRepository.save(newProgress);
        }
    }

    // Get Progress by Course and User
    public List<UserContentProgress> getUserProgressByCourse(Long userId, Long courseId) {
        return progressRepository.findByUserIdAndContent_Section_Course_Id(userId, courseId);
    }
}
