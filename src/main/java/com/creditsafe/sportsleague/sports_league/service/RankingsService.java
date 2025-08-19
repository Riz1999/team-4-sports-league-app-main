package com.creditsafe.sportsleague.sports_league.service;

import com.creditsafe.sportsleague.sports_league.model.RankingsPlayer;

import java.util.List;

public interface RankingsService {
    List<RankingsPlayer> getRankedPlayers(String sport, String sortBy, String search);
}
