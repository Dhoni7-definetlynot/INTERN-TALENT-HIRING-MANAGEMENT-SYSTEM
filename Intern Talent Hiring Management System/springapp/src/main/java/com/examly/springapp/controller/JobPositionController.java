package com.examly.springapp.controller;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.examly.springapp.model.JobPosition;

@RestController
@RequestMapping("/api/jobpositions")
@CrossOrigin(origins = "http://localhost:*", allowedHeaders = "*", methods = {RequestMethod.GET, RequestMethod.POST, RequestMethod.PUT, RequestMethod.DELETE})
public class JobPositionController {

    private List<JobPosition> positions = new ArrayList<>();
    private Long idCounter = 1L;

    @PostMapping
    public ResponseEntity<JobPosition> addJobPosition(@RequestBody JobPosition jobPosition) {
        jobPosition.setPositionId(idCounter++);
        positions.add(jobPosition);
        return new ResponseEntity<>(jobPosition, HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<JobPosition>> getAllJobPositions() {
        return ResponseEntity.ok(positions);
    }

    @GetMapping("/{id}")
    public ResponseEntity<JobPosition> getJobPositionById(@PathVariable Long id) {
        return positions.stream()
                .filter(p -> p.getPositionId().equals(id))
                .findFirst()
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/{id}")
    public ResponseEntity<JobPosition> updateJobPosition(@PathVariable Long id,
                                                         @RequestBody JobPosition updated) {
        for (JobPosition pos : positions) {
            if (pos.getPositionId().equals(id)) {
                pos.setPositionTitle(updated.getPositionTitle());
                pos.setDescription(updated.getDescription());
                pos.setLocation(updated.getLocation());
                pos.setExperienceRequired(updated.getExperienceRequired());
                pos.setOpenings(updated.getOpenings());
                return ResponseEntity.ok(pos);
            }
        }
        return ResponseEntity.notFound().build();
    }

    @GetMapping("/search/{keyword}")
    public ResponseEntity<List<JobPosition>> searchJobPositions(@PathVariable String keyword) {

        List<JobPosition> result = positions.stream()
                .filter(p ->
                        p.getPositionTitle().toLowerCase().contains(keyword.toLowerCase()) ||
                        p.getDescription().toLowerCase().contains(keyword.toLowerCase())
                )
                .collect(Collectors.toList());

        return ResponseEntity.ok(result);
    }
}
