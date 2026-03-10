package com.Steam.Domain.entities.game;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Autor {
    private String nombre;
    private Integer edad;
    private List<Contacto> contacto;
    private List<Game> juegos;

}
