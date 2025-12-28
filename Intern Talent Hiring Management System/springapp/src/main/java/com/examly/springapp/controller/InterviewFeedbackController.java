package com.examly.springapp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.examly.springapp.model.InterviewFeedback;
import com.examly.springapp.service.InterviewFeedbackService;

@RestController
@RequestMapping({"/api/interviewfeedbacks","/api/interview-feedbacks","/api/interviewfeedback","/api/interview-feedback"})
@CrossOrigin(origins = "*", allowedHeaders = "*")
public class InterviewFeedbackController {
    
    @Autowired
    private InterviewFeedbackService interviewFeedbackService;

    @PostMapping
    public ResponseEntity<InterviewFeedback> addInterviewFeedback(@RequestBody InterviewFeedback feedback) {
        return new ResponseEntity<>(interviewFeedbackService.addInterviewFeedback(feedback), HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<InterviewFeedback>> getAllInterviewFeedbacks() {
        return ResponseEntity.ok(interviewFeedbackService.getAllInterviewFeedbacks());
    }

    @GetMapping("/{id}")
    public ResponseEntity<InterviewFeedback> getInterviewFeedbackById(@PathVariable Long id) {
        return ResponseEntity.ok(interviewFeedbackService.getInterviewFeedbackById(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<InterviewFeedback> updateInterviewFeedback(
            @PathVariable Long id,
            @RequestBody InterviewFeedback feedback) {
        return ResponseEntity.ok(interviewFeedbackService.updateInterviewFeedback(id, feedback));
    }

    @GetMapping("/application/{id}")
    public ResponseEntity<List<InterviewFeedback>> getFeedbacksByJobApplication(@PathVariable Long id) {
        return ResponseEntity.ok(interviewFeedbackService.getFeedbacksByJobApplication(id));
    }
}
