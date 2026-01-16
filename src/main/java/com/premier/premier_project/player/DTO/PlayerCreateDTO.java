package com.premier.premier_project.player.DTO;

import com.premier.premier_project.player.Player;

public class PlayerCreateDTO {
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
    public Double getYellowCards() { return yellowCards; }
    public Double getRedCards() { return redCards; }
    public Double getExpectedGoals() { return expectedGoals; }
    public Double getExpectedAssists() { return expectedAssists; }
    public String getTeamName() { return teamName; }

}
