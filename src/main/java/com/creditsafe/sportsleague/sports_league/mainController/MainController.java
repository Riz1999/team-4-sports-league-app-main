package com.creditsafe.sportsleague.sports_league.mainController;


import com.creditsafe.sportsleague.sports_league.FeedbackRepository.FeedbackRepository;
import com.creditsafe.sportsleague.sports_league.feedback.Feedback;
import com.creditsafe.sportsleague.sports_league.fixture.fixture;
import com.creditsafe.sportsleague.sports_league.model.RankingsPlayer;
import com.creditsafe.sportsleague.sports_league.repository.RankingsPlayerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.ModelAndView;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import com.creditsafe.sportsleague.sports_league.fixture.fixtureService;


import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

@Controller
@RequestMapping("/")
public class MainController {

    @Autowired
    private FeedbackRepository feedbackRepository;
    @Autowired
    private RankingsPlayerRepository rankingsPlayerRepository;
    @Autowired
    private fixtureService fixtureService;



    @GetMapping

    public String index() {
        return "index/index";
    }

    @GetMapping("/home")

    public String home(Model model) {

        Pageable pageable = PageRequest.of(0, 3);
        List<Feedback> approvedFeedbacks = feedbackRepository.findApprovedFeedbacks(pageable);
        model.addAttribute("approvedFeedbacks", approvedFeedbacks);
//        List<Player> players = new ArrayList<>();
//        model.addAttribute("players", players);
        List<RankingsPlayer> players = rankingsPlayerRepository.getPlayersBySport("Dart", "win_count");
        for (int i = 0; i < players.size(); i++) {
            players.get(i).setRanking(i + 1);
        }

        List<RankingsPlayer> topFivePlayers = players.stream()
                .limit(5)
                .toList();

        List<RankingsPlayer> tennisPlayers = rankingsPlayerRepository.getPlayersBySport("Table Tennis", "win_count");
        for (int i = 0; i < tennisPlayers.size(); i++) {
            tennisPlayers.get(i).setRanking(i + 1);
        }
        List<RankingsPlayer> topFiveTennisPlayers = tennisPlayers.stream()
                .limit(5)
                .toList();

        List<RankingsPlayer> poolPlayers = rankingsPlayerRepository.getPlayersBySport("Pool", "win_count");
        for (int i = 0; i < poolPlayers.size(); i++) {
            poolPlayers.get(i).setRanking(i + 1);
        }

        List<RankingsPlayer> topFivePoolPlayers = poolPlayers.stream()
                .limit(5)
                .toList();

        List<fixture> fixtures= fixtureService.getAllFixtures();
        List<fixture> topFixtures = fixtures.stream()
                .limit(5)
                .toList();
        model.addAttribute("topFixtures", topFixtures);
        model.addAttribute("players", topFivePlayers);
        model.addAttribute("tennisPlayers", topFiveTennisPlayers);
        model.addAttribute("poolPlayers", topFivePoolPlayers);
        return "index/index";
    }


    @GetMapping("/feedbacks")
    public ModelAndView listFeedbacks() {
        List<Feedback> feedbacks = feedbackRepository.findAll();
        ModelAndView mav = new ModelAndView("feedback/feedback_list");
        mav.addObject("feedbacks", feedbacks);
        return mav;
    }


    @GetMapping("/feedbacks/new")
    public String showFeedbackForm() {
        return "feedback/feedback_form";
    }


    @PostMapping("/feedbacks/save")
    public String saveFeedback(@RequestParam String name,
                               @RequestParam String email,
                               @RequestParam String feedbackText,
                               RedirectAttributes redirectAttributes) {
        if (name == null || name.trim().isEmpty() || name.length() > 20) {
            redirectAttributes.addFlashAttribute("errorMessage", "Name is required and must be less than 20 characters.");
            return "redirect:/home";
        }
        if (email == null || email.trim().isEmpty() || email.length() > 50) {
            redirectAttributes.addFlashAttribute("errorMessage", "Email is required and must be less than 50 characters.");
            return "redirect:/home";
        }
        if (feedbackText == null || feedbackText.trim().isEmpty() || feedbackText.length() > 100) {
            redirectAttributes.addFlashAttribute("errorMessage", "Feedback is required and must be less than 100 characters.");
            return "redirect:/home";
        }

        Feedback feedback = new Feedback();
        feedback.setName(name);
        feedback.setEmail(email);
        feedback.setFeedbackText(feedbackText);
        feedback.setCreatedAt(new Timestamp(System.currentTimeMillis()));
        feedback.setApproved(false);
        feedbackRepository.save(feedback);


        redirectAttributes.addFlashAttribute("successMessage", "Thank you for your feedback!");


        return "redirect:/home";
    }


    @PostMapping("/admin/deleteFeedback")
    public String deleteFeedback(@RequestParam("id") Long id, RedirectAttributes redirectAttributes) {
        feedbackRepository.deleteById(id);
        redirectAttributes.addFlashAttribute("successMessage", "Feedback deleted successfully!");
        return "redirect:/admin/dashboard";
    }
    @PostMapping ("/admin/approveFeedback")
    public String approveFeedback(@RequestParam("id") Long id, RedirectAttributes redirectAttributes) {
        Feedback feedback = feedbackRepository.findById(id).orElse(null);

        if (feedback != null) {
            feedback.setApproved(true);
            feedbackRepository.save(feedback);
            redirectAttributes.addFlashAttribute("successMessage", "Feedback approved successfully!");
        } else {
            redirectAttributes.addFlashAttribute("errorMessage", "Feedback not found!");
        }

        return "redirect:/admin/dashboard";
    }
    @PostMapping("/admin/unapproveFeedback")
    public String unapproveFeedback(@RequestParam("id") Long id, RedirectAttributes redirectAttributes) {
        Feedback feedback = feedbackRepository.findById(id).orElse(null);

        if (feedback != null) {
            feedback.setApproved(false); // Mark feedback as unapproved
            feedbackRepository.save(feedback);
            redirectAttributes.addFlashAttribute("successMessage", "Feedback approval revoked successfully!");
        } else {
            redirectAttributes.addFlashAttribute("errorMessage", "Feedback not found!");
        }

        return "redirect:/admin/dashboard";
    }




}
