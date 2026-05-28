package com.example.learningportal.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "user_content_progress")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class UserContentProgress {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id")
    private User user;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "content_id")
    private Content content;

    @Column(nullable = false)
    private boolean completed;
}
