package com.premier.premier_project.player;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface PlayerRepository extends JpaRepository<Player, String>, JpaSpecificationExecutor<Player> {
    Player deleteByPlayerName(String player_name);

    Optional<Player> findByPlayerName(String playerName);

    @Query("""
    select player from Player player
        where (:team is null or player.teamName = :team)
        and (:name is null or lower(player.playerName) like lower(concat('%', :name, '%')))
        and (:position is null or player.position = :position)
        and (:nation is null or player.nation = :nation)
    """)
    List<Player> searchPlayers(
        @Param("team") String team,
        @Param("name") String name,
        @Param("position") String position,
        @Param("nation") String nation
    );
}