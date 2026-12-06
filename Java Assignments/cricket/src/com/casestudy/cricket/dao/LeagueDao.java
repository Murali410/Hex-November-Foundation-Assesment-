package com.casestudy.cricket.dao;

import com.casestudy.cricket.entity.Player;
import com.casestudy.cricket.entity.Team;

import java.util.List;
import java.util.Map;

public interface LeagueDao {

    List<Player> getPlayersByTeam(List<Player> pList, long teamId);
    Map<Long, List<Player>> groupPlayersByTeam(List<Team> tList, List<Player> pList);
    Map<String, Integer> totalRunsByTeam(List<Team> tList, List<Player> pList);
    Player getTopScorer(List<Player> pList);
    String getWinningTeam(Map<String, Integer> totals);

}
