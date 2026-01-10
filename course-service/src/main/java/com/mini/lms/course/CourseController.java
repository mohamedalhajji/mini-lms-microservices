package com.mini.lms.course.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/courses")
public class CourseController {

    @GetMapping
    public List<String> list() {
        return List.of("Java Basics", "Spring Boot Intro", "Microservices 101");
    }
}
