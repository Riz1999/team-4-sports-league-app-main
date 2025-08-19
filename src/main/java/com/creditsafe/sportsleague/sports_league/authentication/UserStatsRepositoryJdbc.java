package com.creditsafe.sportsleague.sports_league.authentication;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class UserStatsRepositoryJdbc implements UserStatsRepository{

    @Autowired
    private JdbcTemplate jdbcTemplate;

    public List<String> findSportNamesByUserId(int userId) {
        String sql = "SELECT sport_name FROM user_stats WHERE user_id = ?";
        return jdbcTemplate.queryForList(sql, new Object[]{userId}, String.class);
    }
    // Method to add sport to the user's stats
    public void addSportToUser(int userId, String sportName) {
        String sql = "INSERT INTO user_stats (user_id, sport_name, win_count, loss_count) VALUES (?, ?, 0, 0)";
        jdbcTemplate.update(sql, userId, sportName);  // Initializing win_count and loss_count to 0
    }
    public void removeSportFromUser(int userId, String sportName) {
        String query = "DELETE FROM user_stats WHERE user_id = ? AND sport_name = ?";
        jdbcTemplate.update(query, userId, sportName);
    }

}
