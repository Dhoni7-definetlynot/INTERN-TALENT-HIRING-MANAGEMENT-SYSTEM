package com.examly.springapp.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HomeController {

    @GetMapping("/")
    public String home() {
        return "Application is running. Available endpoints: /api/users, /api/departments, /api/jobpositions, /api/jobapplications, /api/interviewfeedbacks";
    }
}