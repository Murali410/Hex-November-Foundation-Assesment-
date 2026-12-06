package com.casestudy.cricket.dao;

import com.casestudy.cricket.entity.Player;
import com.casestudy.cricket.entity.Team;
import com.casestudy.cricket.repository.LeagueRepository;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class LeagueDaoImpl implements LeagueDao{
    LeagueRepository lr=new LeagueRepository();
    @Override
    public List<Player> getPlayersByTeam(List<Player> pList, long teamId) {
        Map<Long,List<Player>> map = groupPlayersByTeam(lr.getAllTeam(),pList);
        return map.get(teamId);
    }

//    @Override
//    public Map<Long, List<Player>> groupPlayersByTeam(List<Team> tList, List<Player> pList) {
//        Map<Long,List<Player>> map=new HashMap<>();
//        for(Player p:pList){
//            List<Player> player=new ArrayList<>();
//            player.add(p);
//            map.put(p.getId(),player);
//        }
//        return map;
//    }
    @Override
    public Map<Long, List<Player>> groupPlayersByTeam(List<Team> tList, List<Player> pList) {
        Map<Long,List<Player>> map=new HashMap<>();
        for(Player p:pList){
            long id=p.getId();
            if(!map.containsKey(id)){
                map.put(id,new ArrayList<>());
            }
            map.get(id).add(p);
        }
        return map;
    }

    @Override
    public Map<String, Integer> totalRunsByTeam(List<Team> tList, List<Player> pList) {
        Map<String,Integer> map=new HashMap<>();
        for(Player p: pList){
            String name=p.getName();
            if(!map.containsKey(name)){
                map.put(p.getName(),p.getRuns());
            }
            else{
                map.put(p.getName(),map.get(name)+p.getRuns());
            }
        }
        return map;
    }

    @Override
    public Player getTopScorer(List<Player> pList) {
        Player p=null;
        int max=0;
        for(Player pp:pList){
            if(pp.getRuns()>max){
                max=pp.getRuns();
                p=pp;
            }
        }
        return p;
    }

    @Override
    public String getWinningTeam(Map<String, Integer> totals) {
        String winner="";
        Map<String, Integer> map=totalRunsByTeam(lr.getAllTeam(),lr.getAllPlayers());
        int max=0;
        for(String s:map.keySet()){
            if(map.get(s)>max){
                max=map.get(s);
                winner=s;
            }
        }
        return winner;
    }
}
