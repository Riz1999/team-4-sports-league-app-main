package com.creditsafe.sportsleague.sports_league.service;

import com.creditsafe.sportsleague.sports_league.model.RankingsPlayer;
import com.creditsafe.sportsleague.sports_league.repository.RankingsPlayerRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class RankingsServiceImpl implements RankingsService {

    private final RankingsPlayerRepository repository;

    public RankingsServiceImpl(RankingsPlayerRepository repository) {
        this.repository = repository;
    }

    @Override
    public List<RankingsPlayer> getRankedPlayers(String sport, String sortBy, String search) {
        // Fetch sorted players
        List<RankingsPlayer> players = repository.getPlayersBySport(sport, sortBy);

        // Assign rankings
        for (int i = 0; i < players.size(); i++) {
            players.get(i).setRanking(i + 1);
        }

        // Filter by search
        if (search != null && !search.isEmpty()) {
            players = players.stream()
                    .filter(player -> player.getName().toLowerCase().contains(search.toLowerCase()))
                    .collect(Collectors.toList());
        }

        return players;
    }
}
