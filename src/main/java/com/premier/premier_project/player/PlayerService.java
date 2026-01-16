package com.premier.premier_project.player;

import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Component
public class PlayerService {

    private final PlayerRepository playerRepository;

    @Autowired
    public PlayerService(PlayerRepository playerRepository) {
        this.playerRepository = playerRepository;
    }

    public List<Player> searchPlayer(
            String team,
            String name,
            String position,
            String nation) {

        return playerRepository.searchPlayers(team, name, position, nation);
    }

    public Player addPlayer(Player player) {
        return playerRepository.save(player);
    }

    public Player updatePlayer(Player updatedPlayer) {
        Optional<Player> originalPlayer = playerRepository.findByPlayerName(updatedPlayer.getPlayerName());

        if (originalPlayer.isPresent()) {
            Player playerToUpdate = originalPlayer.get();

            playerToUpdate.setPlayerName(updatedPlayer.getPlayerName());
            playerToUpdate.setTeamName(updatedPlayer.getTeamName());
            playerToUpdate.setPosition(updatedPlayer.getPosition());
            playerToUpdate.setNation(updatedPlayer.getNation());
            playerToUpdate.setAge(updatedPlayer.getAge());
            playerToUpdate.setMatchesPlayed(updatedPlayer.getMatchesPlayed());
            playerToUpdate.setStarts(updatedPlayer.getStarts());
            playerToUpdate.setMinutesPlayed(updatedPlayer.getMinutesPlayed());
            playerToUpdate.setGoals(updatedPlayer.getGoals());
            playerToUpdate.setAssists(updatedPlayer.getAssists());
            playerToUpdate.setPenalties(updatedPlayer.getPenalties());
            playerToUpdate.setYellowCards(updatedPlayer.getYellowCards());
            playerToUpdate.setRedCards(updatedPlayer.getRedCards());
            playerToUpdate.setExpectedGoals(updatedPlayer.getExpectedGoals());
            playerToUpdate.setExpectedAssists(updatedPlayer.getExpectedAssists());

            playerRepository.save(playerToUpdate);

            return playerToUpdate;
        }
        return null;
    }

    @Transactional
    public String deletePlayer(String playerName) {
        Player player = playerRepository.deleteByPlayerName(playerName);

        if(player == null) {
            return null;
        }

        return playerName;
    }
}
