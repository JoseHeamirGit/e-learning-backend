package com.example.learningportal;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;

@SpringBootApplication
@EnableCaching
public class LearningportalApplication {
    public static void main(String[] args) {
        SpringApplication.run(LearningportalApplication.class, args);
    }
}
