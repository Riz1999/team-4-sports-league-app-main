package com.creditsafe.sportsleague.sports_league.player;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;
import com.creditsafe.sportsleague.sports_league.fixture.fixture;
import com.creditsafe.sportsleague.sports_league.authentication.Users;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

@Repository
public class UserSportStatDAO {
    private final JdbcTemplate jdbcTemplate;

    public UserSportStatDAO(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public List<UserSportStat> getUserSportStatsByUserId(int userId) {
        String sql = "SELECT * FROM user_sport_stat WHERE user_id = ?";
        return jdbcTemplate.query(sql, new Object[]{userId}, new UserSportStatMapper());
    }

    // This method should be directly in the DAO class
    public List<fixture> getUpcomingAndPreviousGamesByUserId(int userId) {
        String sql = "SELECT f.game_result_id, f.sport_name, f.user1_id, f.user2_id, f.player1_score, f.player2_score, f.is_finished, " +
                "u1.full_name AS player1_name, u2.full_name AS player2_name " +
                "FROM FIXTURES f " +
                "JOIN USERS u1 ON f.user1_id = u1.user_id " +
                "JOIN USERS u2 ON f.user2_id = u2.user_id " +
                "WHERE (f.user1_id = ? OR f.user2_id = ?) " +
                "ORDER BY f.game_result_id DESC";  // Fetch recent games first

        return jdbcTemplate.query(sql, new Object[]{userId, userId}, new FixtureMapper());
    }

    // UserSportStat RowMapper
    private class UserSportStatMapper implements RowMapper<UserSportStat> {
        @Override
        public UserSportStat mapRow(ResultSet rs, int rowNum) throws SQLException {
            UserSportStat stat = new UserSportStat();
            stat.setUserId(rs.getInt("user_id"));
            stat.setFullName(rs.getString("full_name"));
            stat.setEmail(rs.getString("email"));
            stat.setSportName(rs.getString("sport_name"));
            stat.setPlayedGamesCount(rs.getInt("played_games_count"));
            stat.setWins(rs.getInt("wins"));
            stat.setLosses(rs.getInt("losses"));
            return stat;
        }
    }

    // Fixture RowMapper
    private class FixtureMapper implements RowMapper<fixture> {
        @Override
        public fixture mapRow(ResultSet rs, int rowNum) throws SQLException {
            fixture fixture = new fixture();
            fixture.setGameResultId(rs.getLong("game_result_id"));
            fixture.setSportName(rs.getString("sport_name"));
            fixture.setPlayer1Score(rs.getInt("player1_score"));
            fixture.setPlayer2Score(rs.getInt("player2_score"));
            fixture.setFinished(rs.getBoolean("is_finished"));

            // Mapping players
            Users player1 = new Users();
            player1.setId(rs.getInt("user1_id"));
            player1.setFullName(rs.getString("player1_name"));
            fixture.setPlayer1(player1);

            Users player2 = new Users();
            player2.setId(rs.getInt("user2_id"));
            player2.setFullName(rs.getString("player2_name"));
            fixture.setPlayer2(player2);

            return fixture;
        }
    }
}
