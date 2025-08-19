package com.creditsafe.sportsleague.sports_league.fixture;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
public class fixtureService {
    @Autowired
    private fixtureRepoJdbc fixtureRepoJdbc;
    @Autowired
    private JdbcTemplate jdbcTemplate;

    public List<fixture> getAllFixtures() {
        return fixtureRepoJdbc.findAll();
    }

    public List<fixture> getFixturesBySportName(String sportName) {
        return fixtureRepoJdbc.findBySportName(sportName);
    }

    public fixture getFixtureById(Long fixtureId) {
        return fixtureRepoJdbc.findById(fixtureId);
    }

    public void updateFixture(Long fixtureId, int player1Score, int player2Score, boolean finished, int currentPlayer1Score, int currentPlayer2Score) {
        fixtureRepoJdbc.updateFixture(fixtureId, player1Score, player2Score, finished, currentPlayer1Score, currentPlayer2Score);
        // update win count based on result
        updateUserStats(fixtureId, player1Score, player2Score, currentPlayer1Score, currentPlayer2Score);
    }
    public void updateFixture(Long fixtureId, int player1Score, int player2Score, boolean finished) {
        fixtureRepoJdbc.updateFixture(fixtureId, player1Score, player2Score, finished);
        // update win count based on result
        updateUserStats(fixtureId, player1Score, player2Score);
    }
    private void updateUserStats(Long fixtureId, int player1Score, int player2Score, int currentPlayer1Score, int currentPlayer2Score) {
        // Getting player Ids based on game
        String getPlayerIdsSQL = "SELECT user1_id, user2_id,sport_name FROM FIXTURES WHERE game_result_id = ?";
        Map<String, Object> result = jdbcTemplate.queryForMap(getPlayerIdsSQL, fixtureId);
        int user1Id = (Integer) result.get("user1_id");
        int user2Id = (Integer) result.get("user2_id");
        String sportName= (String) result.get("sport_name");
        //If still win or loss then dont change win and loss counts
        if((currentPlayer1Score>=currentPlayer2Score)!=(player1Score>=player2Score) || (currentPlayer1Score<=currentPlayer2Score)!=(player1Score<=player2Score)) {
            // If Player 1 wins
            if (player1Score > player2Score) {
                updateWinLossCount(user1Id, true, sportName);  // Player 1's win count increases lose decreases
                updateWinLossCount(user2Id, false,sportName); // Player 2's win count decreases lose increases
            }
            // If Player 2 wins
            else if (player2Score > player1Score) {
                updateWinLossCount(user2Id, true,sportName);  // Player 2's win count increases lose decreases
                updateWinLossCount(user1Id, false,sportName); // Player 1's win count decreases lose increases
            }
            else{
//                System.out.println("Hey!");
                if(currentPlayer1Score>currentPlayer2Score) {
                    updateWinLossCount(user1Id, false,sportName); // Player 1's loss count increases
                    updateWinLossCount(user2Id, true,sportName); // Player 2's win count decreases
                }
                else {
                    updateWinLossCount(user1Id, true,sportName); // Player 1's win count increases
                    updateWinLossCount(user2Id, false,sportName); // Player 2's loss count decreases
                }
            }
        }
    }
    private void updateUserStats(Long fixtureId, int player1Score, int player2Score) {
        // Getting player Ids based on game
        String getPlayerIdsSQL = "SELECT user1_id, user2_id,sport_name FROM FIXTURES WHERE game_result_id = ?";
        Map<String, Object> result = jdbcTemplate.queryForMap(getPlayerIdsSQL, fixtureId);
        int user1Id = (Integer) result.get("user1_id");
        int user2Id = (Integer) result.get("user2_id");
        String sportName= (String) result.get("sport_name");
        //If still win or loss then dont change win and loss counts
        // If Player 1 wins
        if (player1Score > player2Score) {
            updateWinCount(user1Id,sportName);  // Player 1's win count increases
            updateLossCount(user2Id,sportName);  // Player 2's loss count increases
        }
        // If Player 2 wins
        else if (player2Score > player1Score) {
            updateWinCount(user2Id,sportName);  // Player 2's win count increases
            updateLossCount(user1Id,sportName);  // Player 1's loss count increases
        }
    }
    private void updateWinLossCount(int userId, boolean isWin, String sportName) {
        String columnToUpdate = isWin ? "win_count" : "loss_count";
        String updateStatsSQL;

        // If it's a win, increase the win count, decrease the loss count
        if (isWin) {
            updateStatsSQL = "UPDATE USER_STATS SET win_count = win_count + 1, loss_count = CASE WHEN loss_count > 0 THEN loss_count - 1 ELSE 0 END WHERE user_id = ? AND sport_name=?";
        }
        // If it's a loss, increase the loss count, decrease the win count
        else {
            updateStatsSQL = "UPDATE USER_STATS SET loss_count = loss_count + 1, win_count = CASE WHEN win_count > 0 THEN win_count - 1 ELSE 0 END WHERE user_id = ? AND sport_name=?";
        }
        //update
        jdbcTemplate.update(updateStatsSQL, userId,sportName);
    }
    private void updateWinCount(int userId, String sportName) {
        // SQL query to increase win count for specific user
        String updateStatsSQL = "UPDATE USER_STATS SET win_count = win_count + 1 WHERE user_id = ? AND sport_name=?";

        jdbcTemplate.update(updateStatsSQL, userId,sportName);
    }
    private void updateLossCount(int userId, String sportName) {
        // SQL query to increase loss count for specific user
        String updateStatsSQL = "UPDATE USER_STATS SET loss_count = loss_count + 1 WHERE user_id = ? AND sport_name=?";

        jdbcTemplate.update(updateStatsSQL, userId,sportName);
    }


    public void updateFixtureFinished(Long fixtureId, boolean finished) {
        fixtureRepoJdbc.updateFinished(fixtureId, finished);
    }

    public List<fixture> getUnfinishedFixturesByUserId(Long userId) {
        return fixtureRepoJdbc.findByUserIdAndFinishedFalse(userId);
    }
}