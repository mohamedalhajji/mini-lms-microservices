package com.mini.lms.enrollment.controller;

import com.mini.lms.enrollment.model.Enrollment;
import com.mini.lms.enrollment.service.EnrollmentService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/enrollments")
public class EnrollmentController {

    private final EnrollmentService service;

    public EnrollmentController(EnrollmentService service) {
        this.service = service;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Enrollment enroll(@RequestHeader("X-User") String username,
                             @RequestBody Map<String, Object> body) {

        Object rawCourseId = body.get("courseId");
        Long courseId = (rawCourseId == null) ? null : ((Number) rawCourseId).longValue();

        return service.enroll(username, courseId);
    }

    @GetMapping("/me")
    public List<Enrollment> myEnrollments(@RequestHeader("X-User") String username) {
        return service.myEnrollments(username);
    }
}
