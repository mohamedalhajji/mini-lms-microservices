package com.mini.lms.enrollment.model;

import jakarta.persistence.*;

@Entity
@Table(
        name = "enrollments",
        uniqueConstraints = @UniqueConstraint(columnNames = {"username", "course_id"})
)
public class Enrollment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String username;

    // Explicit column name so the DB constraint targets the real column name
    @Column(name = "course_id", nullable = false)
    private Long courseId;

    protected Enrollment() {
    }

    public Enrollment(String username, Long courseId) {
        this.username = username;
        this.courseId = courseId;
    }

    public Long getId() {
        return id;
    }

    public String getUsername() {
        return username;
    }

    public Long getCourseId() {
        return courseId;
    }
}
