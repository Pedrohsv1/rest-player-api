package com.premier.premier_project.player;

import com.premier.premier_project.player.DTO.PlayerCreateDTO;
import com.premier.premier_project.player.DTO.PlayerUpdateDTO;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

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

    public Player addPlayer(PlayerCreateDTO dto) {

        Player player = new Player();

        player.setPlayerName(dto.getPlayerName());
        player.setNation(dto.getNation());
        player.setAge(dto.getAge());
        player.setMatchesPlayed(dto.getMatchesPlayed());
        player.setStarts(dto.getStarts());
        player.setMinutesPlayed(dto.getMinutesPlayed());
        player.setYellowCards(dto.getYellowCards());
        player.setRedCards(dto.getRedCards());
        player.setExpectedGoals(dto.getExpectedGoals());
        player.setExpectedAssists(dto.getExpectedAssists());
        player.setTeamName(dto.getTeamName());

        return playerRepository.save(player);
    }

    public Player updatePlayer(PlayerUpdateDTO updatedPlayer) {
        Optional<Player> originalPlayer = playerRepository.findByPlayerName(updatedPlayer.getPlayerName());

        if (originalPlayer.isPresent()) {
            Player playerToUpdate = originalPlayer.get();

            playerToUpdate.setPlayerName(updatedPlayer.getPlayerName());
            playerToUpdate.setTeamName(updatedPlayer.getTeamName());
            playerToUpdate.setNation(updatedPlayer.getNation());
            playerToUpdate.setAge(updatedPlayer.getAge());

            playerRepository.save(playerToUpdate);

            return playerToUpdate;
        }
        return null;
    }

    @Transactional
    public Player deletePlayer(String playerName) {
        Player player = playerRepository.deleteByPlayerName(playerName);

        if(player == null) {
            return null;
        }

        return player;
    }
}
