package com.Steam.Domain.entities.game;

import com.Steam.Domain.entities.Requerimiento;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Game {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id_game;
    @Column(nullable = false, unique = true)
    private String titulo;
    @Column(nullable = false)
    private String descripcion;
    @ManyToOne
    private Autor autor;
    @Enumerated(EnumType.STRING)
    private Genero genero;
    @OneToMany
    private List<Requerimiento> requerimientos;
    @Column(nullable = false)
    private Float precio;

    

}
