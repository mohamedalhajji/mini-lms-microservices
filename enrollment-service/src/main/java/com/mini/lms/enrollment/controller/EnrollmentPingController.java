package com.mini.lms.enrollment.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/enrollments")
public class EnrollmentPingController {

    @GetMapping("/ping")
    public String ping() {
        return "enrollments-ok";
    }
}
