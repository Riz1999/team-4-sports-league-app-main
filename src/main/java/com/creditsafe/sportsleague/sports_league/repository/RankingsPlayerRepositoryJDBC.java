package com.creditsafe.sportsleague.sports_league.repository;

import com.creditsafe.sportsleague.sports_league.model.RankingsPlayer;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class RankingsPlayerRepositoryJDBC implements RankingsPlayerRepository {

    private JdbcTemplate jdbc;

    public RankingsPlayerRepositoryJDBC(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    private RowMapper<RankingsPlayer> playerRowMapper = (rs, rowNum) -> new RankingsPlayer(
            rs.getLong("user_stat_id"),
            rs.getInt("user_id"),
            rs.getString("full_name"),
            rs.getString("sport_name"),
            rs.getInt("win_count"),
            rs.getInt("loss_count")
    );

    // Method to get players by sport and sort them by 'win_count' or 'loss_count' with a dynamic order
    @Override
    public List<RankingsPlayer> getPlayersBySport(String sport, String sortBy) {
        // Validate the sortBy parameter to avoid SQL injection risks
        if (!"win_count".equals(sortBy) && !"loss_count".equals(sortBy)) {
            sortBy = "win_count"; // Default sorting by wins if invalid input
        }

        // Build the SQL query with multi-level sorting logic
        String sql;
        if ("loss_count".equals(sortBy)) {
            // Sort by losses descending, then wins ascending
            sql = "SELECT us.user_stat_id, us.user_id, u.full_name, us.sport_name, us.win_count, us.loss_count " +
                    "FROM USER_STATS us " +
                    "INNER JOIN USERS u ON us.user_id = u.user_id " +
                    "WHERE us.sport_name = ? " +
                    "ORDER BY us.loss_count DESC, us.win_count ASC";
        } else {
            // Default to sorting by wins descending
            sql = "SELECT us.user_stat_id, us.user_id, u.full_name, us.sport_name, us.win_count, us.loss_count " +
                    "FROM USER_STATS us " +
                    "INNER JOIN USERS u ON us.user_id = u.user_id " +
                    "WHERE us.sport_name = ? " +
                    "ORDER BY us.win_count DESC, us.loss_count ASC;";
        }

        return jdbc.query(sql, playerRowMapper, sport);
    }


}