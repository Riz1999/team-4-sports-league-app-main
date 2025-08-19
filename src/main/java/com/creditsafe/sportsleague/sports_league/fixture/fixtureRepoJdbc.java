package com.creditsafe.sportsleague.sports_league.fixture;
import com.creditsafe.sportsleague.sports_league.authentication.UserRepository;
import com.creditsafe.sportsleague.sports_league.authentication.Users;
import org.apache.catalina.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;
import java.util.Map;

@Repository
public class fixtureRepoJdbc implements fixtureRepesitory {
    @Autowired
    private JdbcTemplate jdbcTemplate;

    @Autowired
    private UserRepository userRepository;

    private static final String FIND_BY_SPORT_NAME = "SELECT * FROM FIXTURES WHERE sport_name = ?";
    private static final String FIND_ALL = "SELECT * FROM FIXTURES";
    private static final String FIND_BY_ID = "SELECT * FROM FIXTURES WHERE game_result_id = ?";
    private static final String UPDATE_FIXTURE = "UPDATE FIXTURES SET player1_score = ?, player2_score = ?, is_finished = ? WHERE game_result_id = ?";
    private static final String FIND_BY_USER_ID_UNFINISHED = "SELECT * FROM FIXTURES WHERE (user1_id = ? OR user2_id = ?) AND is_finished = false";

    @Override
    public List<fixture> findBySportName(String sportName) {
        return jdbcTemplate.query(FIND_BY_SPORT_NAME, new Object[]{sportName}, new FixtureRowMapper());
    }
    @Override
    public List<fixture> findAll() {
        return jdbcTemplate.query(FIND_ALL, new FixtureRowMapper());
    }

    @Override
    public fixture findById(Long fixtureId) {
        try {
            return jdbcTemplate.queryForObject(FIND_BY_ID, new Object[]{fixtureId}, new FixtureRowMapper());
        } catch (EmptyResultDataAccessException e) {
            return null;
        }
    }
    @Override
    public void updateFixture(Long fixtureId, int player1Score, int player2Score, boolean finished, int currentPlayer1Score, int currentPlayer2Score) {
        // Update the fixture in the database
        jdbcTemplate.update(UPDATE_FIXTURE, player1Score, player2Score, finished, fixtureId);
    }
    @Override
    public void updateFixture(Long fixtureId, int player1Score, int player2Score, boolean finished) {
        // Update the fixture in the database
        jdbcTemplate.update(UPDATE_FIXTURE, player1Score, player2Score, finished, fixtureId);
    }
    @Override
    public  void updateFinished(Long fixtureId, boolean finished){
        jdbcTemplate.update("UPDATE FIXTURES SET is_finished =? WHERE game_result_id =?", finished, fixtureId);
    }
    @Override
    public List<fixture> findByUserIdAndFinishedFalse(Long userId) {
        return jdbcTemplate.query(FIND_BY_USER_ID_UNFINISHED, new Object[]{userId, userId}, new FixtureRowMapper());
    }
    private class FixtureRowMapper implements RowMapper<fixture> {
        @Override
        public fixture mapRow(ResultSet rs, int rowNum) throws SQLException {
            fixture fixture = new fixture();
            fixture.setGameResultId(rs.getLong("game_result_id"));
            fixture.setSportName(rs.getString("sport_name"));

            Users player1 = userRepository.findById(rs.getLong("user1_id")).orElse(null);
            Users player2 = userRepository.findById(rs.getLong("user2_id")).orElse(null);
            fixture.setPlayer1(player1);
            fixture.setPlayer2(player2);
            fixture.setPlayer1Score(rs.getInt("player1_score"));
            fixture.setPlayer2Score(rs.getInt("player2_score"));
            fixture.setFinished(rs.getBoolean("is_finished"));
            return fixture;
        }
    }
}