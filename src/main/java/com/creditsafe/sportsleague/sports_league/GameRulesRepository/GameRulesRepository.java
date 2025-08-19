package com.creditsafe.sportsleague.sports_league.GameRulesRepository;
import com.creditsafe.sportsleague.sports_league.gameRules.GameRules;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface GameRulesRepository extends JpaRepository<GameRules, Long> {
    List<GameRules> findAllByGameName(String gameName);
}
