package com.mini.lms.enrollment.service;

import com.mini.lms.enrollment.client.CourseClient;
import com.mini.lms.enrollment.model.Enrollment;
import com.mini.lms.enrollment.repo.EnrollmentRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class EnrollmentService {

    private final EnrollmentRepository repo;
    private final CourseClient courseClient;

    public EnrollmentService(EnrollmentRepository repo, CourseClient courseClient) {
        this.repo = repo;
        this.courseClient = courseClient;
    }

    public Enrollment enroll(String username, Long courseId) {
        if (courseId == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "courseId is required");
        }

        if (!courseClient.courseExists(courseId)) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Course not found");
        }

        repo.findByUsernameAndCourseId(username, courseId).ifPresent(e -> {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Already enrolled");
        });

        return repo.save(new Enrollment(username, courseId));
    }

    public List<Enrollment> myEnrollments(String username) {
        return repo.findByUsername(username);
    }
}
