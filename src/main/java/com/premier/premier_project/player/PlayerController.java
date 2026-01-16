package com.premier.premier_project.player;

import com.premier.premier_project.player.DTO.PlayerCreateDTO;
import com.premier.premier_project.player.DTO.PlayerDTO;
import com.premier.premier_project.player.DTO.PlayerUpdateDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(path = "players")
public class PlayerController {
    private final PlayerService playerService;

    @Autowired
    public PlayerController(PlayerService playerService) {
        this.playerService = playerService;
    }


    @GetMapping
    public List<PlayerDTO> GetPlayer(@RequestParam(required = false) String team,
                                     @RequestParam(required = false) String name,
                                     @RequestParam(required = false) String position,
                                     @RequestParam(required = false) String nation) {
        return playerService.searchPlayer(team, name, position, nation).stream().map(PlayerDTO::toDTO).toList();
    }

    @PostMapping
    public ResponseEntity<PlayerDTO> addPlayer(@RequestBody PlayerCreateDTO player) {
        PlayerDTO createdPlayer = PlayerDTO.toDTO(playerService.addPlayer(player));

        return new ResponseEntity<>(createdPlayer, HttpStatus.CREATED);
    }

    @PutMapping
    public  ResponseEntity<PlayerDTO> updatePlayer(@RequestBody PlayerUpdateDTO updatedPlayer) {
        Player newUpdatedPlayer = playerService.updatePlayer(updatedPlayer);

        if(newUpdatedPlayer == null) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }

        PlayerDTO responsePlayer = PlayerDTO.toDTO(newUpdatedPlayer);

        return new ResponseEntity<>(responsePlayer, HttpStatus.OK);
    }

    @DeleteMapping("/{playerName}")
    public  ResponseEntity<PlayerDTO> removePlayer(@PathVariable String playerName) {
        Player playerDeleted = playerService.deletePlayer(playerName);

        if(playerDeleted == null) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }

        PlayerDTO responsePlayer = PlayerDTO.toDTO(playerDeleted);

        return new ResponseEntity<>(responsePlayer, HttpStatus.OK);
    }
}
