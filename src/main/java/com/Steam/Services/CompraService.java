package com.Steam.Services;

import com.Steam.Domain.entities.Compra;
import com.Steam.Domain.entities.Player;
import com.Steam.Domain.entities.game.Game;
import com.Steam.Domain.repositories.CompraRepository;
import com.Steam.Domain.repositories.PlayerRepository;
import com.Steam.Exceptions.GameNotFoundException;
import com.Steam.Exceptions.InvalidDataException;
import com.Steam.Exceptions.PlayerNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;

public class CompraService {

    @Autowired
    private CompraRepository compraRepository;
    private PlayerRepository playerRepository;

    public List<Compra> verCompras(Long idPlayer) {
        if(idPlayer < 1) {
            throw new InvalidDataException("El jugador debe tener un ID válido");
        }
        Player player  = playerRepository.getPlayerById(idPlayer);
        if(idPlayer == null) {
            throw new PlayerNotFoundException("No se pudo encontrar el jugador con el ID: ${idPlayer}");
        }
        List<Compra> compras = compraRepository.getComprasByPlayerId(idPlayer);
        if(compras == null || compras.isEmpty()) {
            return List.of();
        }
        return compras;
    }

    public void realizarCompra(Compra compra) {
        //Validar que el juego exista
        Game juego = gameRepository.getGameByTitulo(compra.getGame().getTitulo());
        if(juego == null){
            throw new GameNotFoundException("No se pudo encontrar el juego con el título: ${compra.getGame().getTitulo()}");
        }
        //Validar que el jugador exista
        Player player = playerRepository.getPlayerById(compra.getComprador().getId());
        if(player == null){
            throw new PlayerNotFoundException("No se pudo encontrar el jugador con el ID: ${compra.getComprador().getId()}");
        }
        //Registrar la compra
        playerService.agregarJuegoComprado(player, juego);
        compraRepository.save(compra);
    }

}
