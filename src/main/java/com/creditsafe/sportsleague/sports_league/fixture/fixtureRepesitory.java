package com.creditsafe.sportsleague.sports_league.fixture;
import java.util.List;

import java.util.List;
public interface fixtureRepesitory{
        List<fixture> findBySportName(String sportName);
        List<fixture> findAll();
        fixture findById(Long fixtureId);
        void updateFixture(Long fixtureId, int player1Score, int player2Score, boolean finished, int currentPlayer1Score, int currentPlayer2Score);
        void updateFixture(Long fixtureId, int player1Score, int player2Score, boolean finished);

        void updateFinished(Long fixtureId, boolean finished);
        List<fixture> findByUserIdAndFinishedFalse(Long userId);
}