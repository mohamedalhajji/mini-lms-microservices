package com.mini.lms.enrollment.controller;

import com.mini.lms.enrollment.model.Enrollment;
import com.mini.lms.enrollment.repo.EnrollmentRepository;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/enrollments")
public class EnrollmentController {

    private final EnrollmentRepository repo;

    public EnrollmentController(EnrollmentRepository repo) {
        this.repo = repo;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Enrollment enroll(@RequestHeader("X-User") String username,
                             @RequestBody Map<String, Object> body) {

        Object rawCourseId = body.get("courseId");
        if (rawCourseId == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "courseId is required");
        }

        Long courseId = ((Number) rawCourseId).longValue();

        repo.findByUsernameAndCourseId(username, courseId).ifPresent(e -> {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Already enrolled");
        });

        return repo.save(new Enrollment(username, courseId));
    }

    @GetMapping("/me")
    public List<Enrollment> myEnrollments(@RequestHeader("X-User") String username) {
        return repo.findByUsername(username);
    }
}
