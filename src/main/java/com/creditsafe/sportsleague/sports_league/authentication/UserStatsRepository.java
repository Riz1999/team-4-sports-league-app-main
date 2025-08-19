package com.creditsafe.sportsleague.sports_league.authentication;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface UserStatsRepository{

     List<String> findSportNamesByUserId(int userId);
     void addSportToUser(int userId, String sportName);
     void removeSportFromUser(int userId, String sportName);
}