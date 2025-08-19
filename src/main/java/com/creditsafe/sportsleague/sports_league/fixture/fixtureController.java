package com.creditsafe.sportsleague.sports_league.fixture;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;
@Controller
@RequestMapping("/fixture")
public class fixtureController {
    @Autowired
    private fixtureRepoJdbc fixtureRepoJdbc;
    @GetMapping
    public String getAllFixture(Model model) {
        // Fetch all fixtures from the repository directly
        List<fixture> fixtures = fixtureRepoJdbc.findAll();

        // Add the list of fixtures to the model
        model.addAttribute("fixtures", fixtures);

        // Return the view name (assuming Thymeleaf or another template engine is being used)
        return "fixture/fixture";
    }
}