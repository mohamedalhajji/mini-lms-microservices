package com.mini.lms.course.controller;

import com.mini.lms.course.model.Course;
import com.mini.lms.course.repo.CourseRepository;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class CourseController {

    private final CourseRepository repo;

    public CourseController(CourseRepository repo) {
        this.repo = repo;
    }

    @GetMapping("/courses")
    public List<Course> list() {
        return repo.findAll();
    }
}
