package com.example.learningportal.model;
import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Content {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String type;  
    private String url;  

    @ManyToOne
    @JoinColumn(name = "section_id")
    @JsonBackReference  // Prevents infinite recursion
    private Section section;
}
