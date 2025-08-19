    package com.creditsafe.sportsleague.sports_league.player;

    import org.springframework.beans.factory.annotation.Autowired;
    import org.springframework.stereotype.Controller;
    import org.springframework.ui.Model;
    import org.springframework.web.bind.annotation.GetMapping;
    import org.springframework.web.bind.annotation.PathVariable;
    import com.creditsafe.sportsleague.sports_league.fixture.fixture;

    import java.util.List;

    @Controller
    public class UserSportStatController {

        private final UserSportStatDAO userSportStatDAO;

        @Autowired
        public UserSportStatController(UserSportStatDAO userSportStatDAO) {
            this.userSportStatDAO = userSportStatDAO;
        }

        @GetMapping("/player/{playerId}")
        public String getUserSportStatsByPlayerId(@PathVariable int playerId, Model model) {
            List<UserSportStat> stats = userSportStatDAO.getUserSportStatsByUserId(playerId);
            List<fixture> fixtures = userSportStatDAO.getUpcomingAndPreviousGamesByUserId(playerId);
            model.addAttribute("userSportStats", stats);
            model.addAttribute("fixtures", fixtures);
            return "player/player"; //
        }

    }
