package com.creditsafe.sportsleague.sports_league.repository;

import com.creditsafe.sportsleague.sports_league.model.RankingsPlayer;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface RankingsPlayerRepository {

    List<RankingsPlayer> getPlayersBySport(String sport, String sortBy);

}
