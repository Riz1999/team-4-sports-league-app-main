package com.creditsafe.sportsleague.sports_league.globalModelAttribute;


import com.creditsafe.sportsleague.sports_league.feedback.Feedback;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ModelAttribute;

@ControllerAdvice
public class GlobalModelAttribute {

    @ModelAttribute("feedback")
    public Feedback feedback() {
        return new Feedback();
    }
}
