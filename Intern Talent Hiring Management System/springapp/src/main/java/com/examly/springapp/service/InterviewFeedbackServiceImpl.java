package com.examly.springapp.service;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.examly.springapp.model.InterviewFeedback;

@Service
public class InterviewFeedbackServiceImpl implements InterviewFeedbackService {

    private List<InterviewFeedback> feedbackList = new ArrayList<>();
    private Long idCounter = 1L;

    @Override
    public InterviewFeedback addInterviewFeedback(InterviewFeedback feedback) {
        feedback.setFeedbackId(idCounter++);
        feedbackList.add(feedback);
        return feedback;
    }

    @Override
    public List<InterviewFeedback> getAllInterviewFeedbacks() {
        return feedbackList;
    }

    @Override
    public InterviewFeedback getInterviewFeedbackById(Long id) {
        return feedbackList.stream()
                .filter(f -> f.getFeedbackId().equals(id))
                .findFirst()
                .orElse(null);
    }

    @Override
    public InterviewFeedback updateInterviewFeedback(Long id, InterviewFeedback feedback) {
        InterviewFeedback existing = getInterviewFeedbackById(id);
        if (existing != null) {
            existing.setContent(feedback.getContent());
            existing.setIsInternal(feedback.getIsInternal());
            existing.setInterviewRound(feedback.getInterviewRound());
        }
        return existing;
    }

    @Override
    public List<InterviewFeedback> getFeedbacksByJobApplication(Long applicationId) {
        return feedbackList.stream()
                .filter(f -> f.getJobApplication() != null && 
                        f.getJobApplication().getId() != null &&
                        f.getJobApplication().getId().equals(applicationId))
                .collect(Collectors.toList());
    }
}
