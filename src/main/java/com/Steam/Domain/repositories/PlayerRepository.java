package com.Steam.Domain.repositories;

import com.Steam.Domain.entities.Player;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.Repository;
import org.springframework.data.repository.query.Param;

public interface PlayerRepository extends Repository<Player, Long> {

    @Query("SELECT p FROM Player p WHERE p.id_player = :id_player")
    public Player findPlayerById(@Param("id_player") Long id_player);
}
