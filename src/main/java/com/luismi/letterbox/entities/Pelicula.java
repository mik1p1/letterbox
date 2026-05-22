//COLECCION PRINCIPAL DE MONGODB, CONTIENE LOS DATOS DE LA PELICULA Y SUS VALORACIONES ANIDADAS
package com.luismi.letterbox.entities;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.ArrayList;
import java.util.List;

@Document(collection = "peliculas")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Pelicula {

    @Id
    private String id;

    @NotBlank
    private String titulo;

    @NotBlank
    private String director;

    @NotNull
    private Integer anio;

    @NotBlank
    private String genero;

    private List<Valoracion> valoraciones = new ArrayList<>();
}