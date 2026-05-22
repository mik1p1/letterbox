//CLASE ANIDADA DENTRO DE PELICULA, REPRESENTA UNA VALORACION DE UN USUARIO
package com.luismi.letterbox.entities;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Valoracion {

    @NotBlank
    private String usuario;

    @NotNull
    @Min(1)
    @Max(5)
    private Integer puntuacion;

    private String comentario;
}