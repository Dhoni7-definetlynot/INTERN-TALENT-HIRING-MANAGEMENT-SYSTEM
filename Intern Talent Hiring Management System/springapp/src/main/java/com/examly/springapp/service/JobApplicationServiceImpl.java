package com.examly.springapp.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.examly.springapp.model.JobApplication;

@Service
public class JobApplicationServiceImpl implements JobApplicationService {

    private List<JobApplication> applicationList = new ArrayList<>();
    private Long idCounter = 1L;

    // Seed a sample application so GET returns something by default
    public JobApplicationServiceImpl() {
        JobApplication sample = new JobApplication();
        sample.setCoverLetter("Sample cover letter");
        sample.setResumeUrl("/resumes/sample.pdf");
        sample.setStatus("APPLIED");
        sample.setPriority("NORMAL");
        addJobApplication(sample);
    }

    @Override
    public JobApplication addJobApplication(JobApplication application) {
        application.setApplicationId(idCounter++);
        applicationList.add(application);
        return application;
    }

    @Override
    public List<JobApplication> getAllJobApplications() {
        return applicationList;
    }

    @Override
    public JobApplication getJobApplicationById(Long id) {
        return applicationList.stream()
                .filter(a -> a.getApplicationId().equals(id))
                .findFirst()
                .orElse(null);
    }

    @Override
    public JobApplication updateJobApplication(Long id, JobApplication application) {
        JobApplication existing = getJobApplicationById(id);
        if (existing != null) {
            existing.setCoverLetter(application.getCoverLetter());
            existing.setResumeUrl(application.getResumeUrl());
            existing.setStatus(application.getStatus());
            existing.setPriority(application.getPriority());
        }
        return existing;
    }

    @Override
    public boolean deleteJobApplication(Long id) {
        return applicationList.removeIf(a -> a.getApplicationId().equals(id));
    }
}
