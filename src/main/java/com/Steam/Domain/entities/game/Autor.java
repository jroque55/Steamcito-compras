package com.Steam.Domain.entities.game;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Autor {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id_autor;
    @Column(nullable = false)
    private String nombre;
    @Column(nullable = false)
    private Integer edad;
    @OneToMany
    private List<Contacto> contacto;
    @OneToMany
    private List<Game> juegos;

}
