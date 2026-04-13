package com.example.learningportal.service;

import com.example.learningportal.model.Course;
import com.example.learningportal.model.User;
import com.example.learningportal.model.UserCourse;
import com.example.learningportal.repository.CourseRepository;
import com.example.learningportal.repository.UserCourseRepository;
import com.example.learningportal.repository.UserRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserCourseService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private CourseRepository courseRepository;

    @Autowired
    private UserCourseRepository userCourseRepository;

    // 1️⃣ Register Student to Course
    public void registerStudentToCourse(Long userId, Long courseId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));
        Course course = courseRepository.findById(courseId)
                .orElseThrow(() -> new RuntimeException("Course not found"));

        UserCourse userCourse = new UserCourse();
        userCourse.setUser(user);
        userCourse.setCourse(course);
        userCourse.setProgress(0);  // Initial progress

        userCourseRepository.save(userCourse);
    }

    // 2️⃣ Get Courses by Student
    public List<UserCourse> getCoursesByStudent(Long userId) {
        return userCourseRepository.findByUserId(userId);
    }

    // 3️⃣ Get Students and Their Progress by Course
    public List<UserCourse> getStudentsByCourse(Long courseId) {
        return userCourseRepository.findByCourseId(courseId);
    }

    // 4️⃣ Unenroll Student from Course
    public void unenrollStudentFromCourse(Long userId, Long courseId) {
        List<UserCourse> userCourses = userCourseRepository.findByUserIdAndCourseId(userId, courseId);
        if (userCourses.isEmpty()) {
            throw new RuntimeException("User not registered to course");
        }
    
        // Delete all matching entries
        userCourseRepository.deleteAll(userCourses);
    }
}
