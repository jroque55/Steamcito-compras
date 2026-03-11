package com.Steam.Services;

import com.Steam.Domain.entities.Compra;
import com.Steam.Domain.entities.Player;
import com.Steam.Domain.entities.game.Game;
import com.Steam.Domain.repositories.CompraRepository;
import com.Steam.Domain.repositories.GameRepository;
import com.Steam.Domain.repositories.PlayerRepository;
import com.Steam.Exceptions.InvalidDataException;
import com.Steam.Exceptions.ResourceNotFoundException;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

public class CompraService {

    private CompraRepository compraRepository;
    private PlayerRepository playerRepository;
    private GameRepository gameRepository;
    private PlayerService playerService;

    public List<Compra> verCompras(Long idPlayer) {
        if(idPlayer < 1) {
            throw new InvalidDataException("El jugador debe tener un ID válido");
        }
        Player player  = playerRepository.findPlayerById(idPlayer);
        if(player == null) {
            throw new ResourceNotFoundException("Player", "id", idPlayer);
        }
        List<Compra> compras = compraRepository.findByOwnerId(idPlayer);
        if(compras == null || compras.isEmpty()) {
            return List.of();
        }
        return compras;
    }

    @Transactional
    public void realizarCompra(Compra compra) {
        //Validar que los juegos existan
        for(Game game : compra.getGames()) {
            Game juego = gameRepository.findGameByTitulo(game.getTitulo());
            if(juego == null){
                throw new ResourceNotFoundException("Juego", "titulo", game.getTitulo());
            }
        }
        //Validar que el jugador exista
        Player player = playerRepository.findPlayerById(compra.getOwner().getId_player());
        if(player == null){
            throw new ResourceNotFoundException("Player", "id", compra.getOwner().getId_player());
        }

        for(Game game : compra.getGames()) {
            playerService.agregarJuegoComprado(player, game);
        }
        Compra nuevaCompra = new Compra();
        nuevaCompra.setGames(compra.getGames());
        nuevaCompra.setOwner(player);
    }

}
