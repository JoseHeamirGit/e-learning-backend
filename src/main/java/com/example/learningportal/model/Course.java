package com.example.learningportal.model;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.*;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Entity
@Table(name = "courses", indexes = {
        @Index(name = "idx_course_category", columnList = "category")})
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class Course {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String title;

    private String description;
    private String instructor;
    private double price;
    private String category;

    @Builder.Default
    private Integer availableSeats = 0;

    @Version
    private Long version;

    @OneToMany(mappedBy = "course", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    @JsonManagedReference
    private List<Section> sections;

    @OneToMany(mappedBy="course")
    private List<UserCourse> enrollments;

    // @ManyToMany(mappedBy = "courses", fetch = FetchType.LAZY)
    // private Set<User> students = new HashSet<>();
}
