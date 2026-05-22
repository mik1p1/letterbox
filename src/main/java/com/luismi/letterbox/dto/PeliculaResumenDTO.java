//DTO QUE DEVUELVE EL TITULO, DIRECTOR, AÑO Y MEDIA DE PUNTUACIONES DE UNA PELICULA
package com.luismi.letterbox.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class PeliculaResumenDTO {

    private String titulo;
    private String director;
    private Integer anio;
    private Double mediaPuntuaciones;
}