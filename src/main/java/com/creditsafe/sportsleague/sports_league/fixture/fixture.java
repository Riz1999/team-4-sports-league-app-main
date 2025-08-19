package com.creditsafe.sportsleague.sports_league.fixture;

import com.creditsafe.sportsleague.sports_league.authentication.Users;
import jakarta.persistence.*;
import org.apache.catalina.User;

@Entity
@Table(name = "FIXTURES")
public class fixture {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "game_result_id")
    private Long gameResultId;

    @ManyToOne
    @JoinColumn(name = "user1_id",referencedColumnName ="user_id")
    private Users player1;
    @ManyToOne
    @JoinColumn(name = "user2_id",referencedColumnName ="user_id")
    private Users player2;

    @Column(name = "sport_name")
    private String sportName;

    @Column(name = "player1_score")
    private int player1Score;

    @Column(name = "player2_score")
    private int player2Score;

    @Column(name = "is_finished")
    private boolean isFinished;

    public fixture() {}

    public Users getPlayer1() {
        return player1;
    }

    public void setPlayer1(Users player1) {
        this.player1 = player1;
    }

    public Users getPlayer2() {
        return player2;
    }

    public void setPlayer2(Users player2) {
        this.player2 = player2;
    }

    public fixture(Users player1, Users player2, String sportName, int player1Score, int player2Score, boolean isFinished) {
        this.player1 = player1;
        this.player2 = player2;
        this.sportName = sportName;
        this.player1Score = player1Score;
        this.player2Score = player2Score;
        this.isFinished = isFinished;
    }

    public Long getGameResultId() {
        return gameResultId;
    }

    public void setGameResultId(Long gameResultId) {
        this.gameResultId = gameResultId;
    }


    public String getSportName() {
        return sportName;
    }

    public void setSportName(String sportName) {
        this.sportName = sportName;
    }

    public int getPlayer1Score() {
        return player1Score;
    }

    public void setPlayer1Score(int player1Score) {
        this.player1Score = player1Score;
    }

    public int getPlayer2Score() {
        return player2Score;
    }

    public void setPlayer2Score(int player2Score) {
        this.player2Score = player2Score;
    }

    public boolean isFinished() {
        return isFinished;
    }

    public void setFinished(boolean finished) {
        isFinished = finished;
    }
}