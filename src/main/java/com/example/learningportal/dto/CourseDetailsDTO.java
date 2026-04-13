package com.example.learningportal.dto;

import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class CourseDetailsDTO {

    private Long courseId;
    private String courseTitle;
    private String instructor;
    private List<String> enrolledStudents;
    private double progressPercentage;  // Overall progress of the course
}
