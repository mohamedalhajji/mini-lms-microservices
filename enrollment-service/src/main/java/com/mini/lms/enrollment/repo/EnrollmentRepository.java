package com.mini.lms.enrollment.repo;

import com.mini.lms.enrollment.model.Enrollment;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface EnrollmentRepository extends JpaRepository<Enrollment, Long> {
    List<Enrollment> findByUsername(String username);
    Optional<Enrollment> findByUsernameAndCourseId(String username, Long courseId);
}
