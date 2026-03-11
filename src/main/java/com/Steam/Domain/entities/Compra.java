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
public class Compra {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id_compra;
    @OneToMany
    private List<Game> games;
    @ManyToOne(cascade = CascadeType.ALL)
    private Player owner;
    @Column(nullable = false)
    private Float precioFinal;

}
