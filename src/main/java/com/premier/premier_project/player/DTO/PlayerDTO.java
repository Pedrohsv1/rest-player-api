package com.premier.premier_project.player.DTO;

import com.premier.premier_project.player.Player;

public class PlayerDTO {
    private String playerName;
    private String nation;
    private Integer age;
    private Integer matchesPlayed;
    private Integer starts;
    private Double minutesPlayed;
    private Double yellowCards;
    private Double redCards;
    private Double expectedGoals;
    private Double expectedAssists;
    private String teamName;

    public PlayerDTO() {
    }

    public PlayerDTO(
            String playerName,
            String nation,
            Integer age,
            Integer matchesPlayed,
            Integer starts,
            Double minutesPlayed,
            Double yellowCards,
            Double redCards,
            Double expectedGoals,
            Double expectedAssists,
            String teamName
    ) {
        this.playerName = playerName;
        this.nation = nation;
        this.age = age;
        this.matchesPlayed = matchesPlayed;
        this.starts = starts;
        this.minutesPlayed = minutesPlayed;
        this.yellowCards = yellowCards;
        this.redCards = redCards;
        this.expectedGoals = expectedGoals;
        this.expectedAssists = expectedAssists;
        this.teamName = teamName;
    }

    public void setPlayerName(String playerName) {
        this.playerName = playerName;
    }
    public void setNation(String nation) {
        this.nation = nation;
    }
    public void setAge(Integer age) {
        this.age = age;
    }
    public void setMatchesPlayed(Integer matchesPlayed) {
        this.matchesPlayed = matchesPlayed;
    }
    public void setStarts(Integer starts) {
        this.starts = starts;
    }
    public void setMinutesPlayed(Double minutesPlayed) {
        this.minutesPlayed = minutesPlayed;
    }
    public void setYellowCards(Double yellowCards) {
        this.yellowCards = yellowCards;
    }
    public void setRedCards(Double redCards) {
        this.redCards = redCards;
    }
    public void setExpectedGoals(Double expectedGoals) {
        this.expectedGoals = expectedGoals;
    }
    public void setExpectedAssists(Double expectedAssists) {
        this.expectedAssists = expectedAssists;
    }
    public void setTeamName(String teamName) {
        this.teamName = teamName;
    }

    public String getPlayerName() {
        return playerName;
    }
    public String getNation() {
        return nation;
    }
    public Integer getAge() {
        return age;
    }
    public Integer getMatchesPlayed() {
        return matchesPlayed;
    }
    public Integer getStarts() {
        return starts;
    }
    public Double getMinutesPlayed() {
        return minutesPlayed;
    }
    public Double getYellowCards() {
        return yellowCards;
    }
    public Double getRedCards() {
        return redCards;
    }
    public Double getExpectedGoals() {
        return expectedGoals;
    }
    public Double getExpectedAssists() {
        return expectedAssists;
    }
    public String getTeamName() {
        return teamName;
    }

    public static PlayerDTO toDTO(Player p) {
        PlayerDTO dto = new PlayerDTO();

        dto.setPlayerName(p.getPlayerName());
        dto.setNation(p.getNation());
        dto.setAge(p.getAge());
        dto.setMatchesPlayed(p.getMatchesPlayed());
        dto.setStarts(p.getStarts());
        dto.setMinutesPlayed(p.getMinutesPlayed());
        dto.setYellowCards(p.getYellowCards());
        dto.setRedCards(p.getRedCards());
        dto.setExpectedGoals(p.getExpectedGoals());
        dto.setExpectedAssists(p.getExpectedAssists());
        dto.setTeamName(p.getTeamName());

        return dto;
    }
}
