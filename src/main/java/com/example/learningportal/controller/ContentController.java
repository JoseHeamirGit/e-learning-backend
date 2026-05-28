package com.example.learningportal.controller;

import com.example.learningportal.dto.request.ContentRequestDTO;
import com.example.learningportal.dto.response.ApiResponse;
import com.example.learningportal.dto.response.ContentResponseDTO;
import com.example.learningportal.service.ContentService;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

// ACTIVITY 3 FIX: ContentRepository removed from controller - was the key layering violation
@RestController
@RequestMapping("/elearn/contents")
@RequiredArgsConstructor
@Tag(name = "Contents", description = "Section content management")
public class ContentController {

    private final ContentService contentService;

    @PostMapping
    public ResponseEntity<ApiResponse<ContentResponseDTO>> addContent(@Valid @RequestBody ContentRequestDTO request) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.success("Content added", contentService.addContent(request)));
    }

    @GetMapping("/section/{sectionId}")
    public ResponseEntity<ApiResponse<List<ContentResponseDTO>>> getContentBySection(@PathVariable Long sectionId) {
        return ResponseEntity.ok(ApiResponse.success("Content fetched", contentService.getContentBySection(sectionId)));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<ContentResponseDTO>> updateContent(
            @PathVariable Long id,
            @Valid @RequestBody ContentRequestDTO request) {
        return ResponseEntity.ok(ApiResponse.success("Content updated", contentService.updateContent(id, request)));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> deleteContent(@PathVariable Long id) {
        contentService.deleteContent(id);
        return ResponseEntity.ok(ApiResponse.success("Content deleted", null));
    }
}
