package com.premier.premier_project.player.DTO;

import com.premier.premier_project.player.Player;

public class PlayerUpdateDTO {
    private String playerName;
    private String nation;
    private String teamName;
    private Integer age;

    public String getPlayerName() {
        return playerName;
    }
    public String getNation() {
        return nation;
    }
    public String getTeamName() {
        return teamName;
    }
    public Integer getAge() {
        return age;
    }
}
