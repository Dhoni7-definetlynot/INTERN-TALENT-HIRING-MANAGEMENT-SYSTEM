package com.examly.springapp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.examly.springapp.model.JobApplication;
import com.examly.springapp.service.JobApplicationService;

@RestController
@RequestMapping("/api/jobapplications")
@CrossOrigin(origins = "*", allowedHeaders = "*", methods = {RequestMethod.GET, RequestMethod.POST, RequestMethod.PUT, RequestMethod.DELETE})
public class JobApplicationController {

    @Autowired
    private JobApplicationService jobApplicationService;

    @PostMapping
    public ResponseEntity<?> createJobApplication(@RequestBody JobApplication application) {
        if (application == null) {
            return ResponseEntity.badRequest().body("Application data required");
        }
        JobApplication created = jobApplicationService.addJobApplication(application);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @GetMapping
    public ResponseEntity<?> getAllJobApplications() {
        List<JobApplication> applications = jobApplicationService.getAllJobApplications();
        if (applications.isEmpty()) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.ok(applications);
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getJobApplicationById(@PathVariable Long id) {
        JobApplication application = jobApplicationService.getJobApplicationById(id);
        if (application == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("Job application not found");
        }
        return ResponseEntity.ok(application);
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> updateJobApplication(@PathVariable Long id, @RequestBody JobApplication application) {
        JobApplication updated = jobApplicationService.updateJobApplication(id, application);
        if (updated == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteJobApplication(@PathVariable Long id) {
        boolean deleted = jobApplicationService.deleteJobApplication(id);
        if (!deleted) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Job application not found");
        }
        return ResponseEntity.noContent().build();
    }
}
