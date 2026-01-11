package com.mini.lms.course.config;

import com.mini.lms.course.model.Course;
import com.mini.lms.course.repo.CourseRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DataSeeder {

    @Bean
    CommandLineRunner seedCourses(CourseRepository repo) {
        return args -> {
            seed(repo, "Java Basics");
            seed(repo, "Spring Boot Intro");
            seed(repo, "Microservices 101");
        };
    }

    private void seed(CourseRepository repo, String title) {
        repo.findByTitle(title).orElseGet(() -> repo.save(new Course(title)));
    }
}
