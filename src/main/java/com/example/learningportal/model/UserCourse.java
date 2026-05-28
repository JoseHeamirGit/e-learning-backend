package com.example.learningportal.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "user_course")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class UserCourse {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id")
    private User user;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "course_id")
    private Course course;

    private int progress;
}
