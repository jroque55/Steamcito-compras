package com.Steam.Services;

import com.Steam.Domain.entities.Player;
import com.Steam.Domain.entities.game.Game;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class PlayerService {

    @Transactional
    public void agregarJuegoComprado(Player player, Game juego){
        player.getComprados().add(juego);
    }

}
