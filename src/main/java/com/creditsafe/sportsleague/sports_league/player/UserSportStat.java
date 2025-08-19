package com.creditsafe.sportsleague.sports_league.player;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class UserSportStat {

    @Id
    private int userId;
    private String fullName;
    private String email;  // Added email field
    private String sportName;
    private int playedGamesCount;
    private int wins;
    private int losses;

    // Getters and setters

    public int getUserId() {
        return userId;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getSportName() {
        return sportName;
    }

    public void setSportName(String sportName) {
        this.sportName = sportName;
    }

    public int getPlayedGamesCount() {
        return playedGamesCount;
    }

    public void setPlayedGamesCount(int playedGamesCount) {
        this.playedGamesCount = playedGamesCount;
    }

    public int getWins() {
        return wins;
    }

    public void setWins(int wins) {
        this.wins = wins;
    }

    public int getLosses() {
        return losses;
    }

    public void setLosses(int losses) {
        this.losses = losses;
    }
}
