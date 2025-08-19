package com.creditsafe.sportsleague.sports_league.service;

import com.creditsafe.sportsleague.sports_league.feedback.Feedback;
import com.creditsafe.sportsleague.sports_league.FeedbackRepository.FeedbackRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class FeedbackService {

    @Autowired
    private FeedbackRepository feedbackRepository;

    public Feedback saveFeedback(Feedback feedback) {
        return feedbackRepository.save(feedback);
    }
}
