package com.Steam.Domain.entities;

import com.Steam.Domain.entities.game.Game;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.util.List;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Player {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id_player;
    @Column(nullable = false)
    private String nombre;
    @Column(nullable = false)
    private Integer nivel;
    @OneToMany
    private List<Game> comprados;
    @OneToMany
    private List<Compra> compras;
    @OneToMany
    private List<Game> favoritos;

}
