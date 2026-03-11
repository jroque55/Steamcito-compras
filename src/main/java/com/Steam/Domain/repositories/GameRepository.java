package com.Steam.Domain.repositories;

import com.Steam.Domain.entities.game.Game;
import org.springframework.data.repository.Repository;

public interface GameRepository extends Repository<Game,Long> {

    public Game findGameByTitulo(String titulo);
}
