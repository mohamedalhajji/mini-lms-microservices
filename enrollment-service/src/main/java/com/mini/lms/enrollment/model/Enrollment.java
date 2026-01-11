package com.mini.lms.enrollment.model;

import jakarta.persistence.*;

@Entity
@Table(name = "enrollments",
       uniqueConstraints = @UniqueConstraint(columnNames = {"username", "courseId"}))
public class Enrollment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String username;

    @Column(nullable = false)
    private Long courseId;

    protected Enrollment() {}

    public Enrollment(String username, Long courseId) {
        this.username = username;
        this.courseId = courseId;
    }

    public Long getId() { return id; }
    public String getUsername() { return username; }
    public Long getCourseId() { return courseId; }
}
