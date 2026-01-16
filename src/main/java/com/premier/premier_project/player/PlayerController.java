package com.premier.premier_project.player;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.repository.query.Param;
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
    public List<Player> GetPlayer(@RequestParam(required = false) String team,
                          @RequestParam(required = false) String name,
                          @RequestParam(required = false) String position,
                          @RequestParam(required = false) String nation) {
        return playerService.searchPlayer(team, name, position, nation);
    }

    @PostMapping
    public ResponseEntity<Player> addPlayer(@RequestBody Player player) {
        Player createdPlayer = playerService.addPlayer(player);

        return new ResponseEntity<>(createdPlayer, HttpStatus.CREATED);
    }

    @PutMapping
    public  ResponseEntity<Player> updatePlayer(@RequestBody Player updatedPlayer) {
        Player newUpdatedPlayer = playerService.updatePlayer(updatedPlayer);

        if(newUpdatedPlayer == null) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }

        return new ResponseEntity<>(newUpdatedPlayer, HttpStatus.OK);
    }

    @DeleteMapping("/{playerName}")
    public  ResponseEntity<String> removePlayer(@PathVariable String playerName) {
        String player = playerService.deletePlayer(playerName);

        System.out.println(player);

        if(player == null) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }

        return new ResponseEntity<>(player, HttpStatus.OK);
    }
}
