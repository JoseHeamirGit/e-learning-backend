package com.example.learningportal.service.impl;

import com.example.learningportal.dto.response.ProgressResponseDTO;
import com.example.learningportal.exception.ResourceNotFoundException;
import com.example.learningportal.model.Content;
import com.example.learningportal.model.User;
import com.example.learningportal.model.UserContentProgress;
import com.example.learningportal.repository.ContentRepository;
import com.example.learningportal.repository.UserContentProgressRepository;
import com.example.learningportal.repository.UserRepository;
import com.example.learningportal.service.UserContentProgressService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j
public class UserContentProgressServiceImpl implements UserContentProgressService {

    private final UserContentProgressRepository progressRepository;
    private final UserRepository userRepository;
    private final ContentRepository contentRepository;

    @Override
    @Transactional  // ACTIVITY 5 FIX: @Transactional prevents race conditions on upsert
    public void markAsCompleted(Long userId, Long contentId) {
        log.info("Marking content {} as completed for user {}", contentId, userId);

        progressRepository.findByUserIdAndContentId(userId, contentId)
                .ifPresentOrElse(
                    progress -> {
                        progress.setCompleted(true);
                        progressRepository.save(progress);
                        log.debug("Updated existing progress record");
                    },
                    () -> {
                        User user = userRepository.findById(userId)
                                .orElseThrow(() -> new ResourceNotFoundException("User not found: " + userId));
                        Content content = contentRepository.findById(contentId)
                                .orElseThrow(() -> new ResourceNotFoundException("Content not found: " + contentId));
                        UserContentProgress newProgress = UserContentProgress.builder()
                                .user(user).content(content).completed(true).build();
                        progressRepository.save(newProgress);
                        log.debug("Created new progress record");
                    }
                );
    }

    @Override
    @Transactional(readOnly = true)
    public List<ProgressResponseDTO> getProgressByCourse(Long userId, Long courseId) {
        return progressRepository
                .findByUserIdAndContent_Section_Course_Id(userId, courseId)
                .stream().map(this::mapToDTO).collect(Collectors.toList());
    }

    private ProgressResponseDTO mapToDTO(UserContentProgress p) {
        return ProgressResponseDTO.builder()
                .contentId(p.getContent().getId())
                .contentType(p.getContent().getType())
                .contentUrl(p.getContent().getUrl())
                .completed(p.isCompleted())
                .build();
    }
}
