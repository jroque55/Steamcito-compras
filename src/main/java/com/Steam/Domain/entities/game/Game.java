package com.Steam.Domain.entities.game;

import com.Steam.Domain.entities.Requerimiento;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Game {

    private String titulo;
    private String descripcion;
    private Autor autor;
    private Genero genero;
    private List<Requerimiento> requerimientos;
    private Float precio;

    

}
