package com.example.learningportal.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class StudentDTO {
    private Long studentId;
    private String studentName;
    private String courseTitle;
    private String courseDescription;
    private double coursePrice;
    private int progress;
}
