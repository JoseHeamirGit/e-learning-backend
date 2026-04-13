package com.example.learningportal.controller;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/elearn/instructor")
public class InstructorController {

    @GetMapping("/dashboard")
    public String instructorDashboard() {
        return "Instructor Dashboard - Only Instructors can access this.";
    }
}

