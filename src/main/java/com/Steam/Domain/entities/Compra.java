package com.Steam.Domain.entities;

import com.Steam.Domain.entities.game.Game;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Compra {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Game juego;
    private Player comprador;
    @Column(nullable = false)
    private Float precio;

}
