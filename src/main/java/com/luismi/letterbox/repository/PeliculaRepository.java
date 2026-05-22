//REPOSITORIO DE MONGODB PARA LA COLECCION PELICULAS
package com.luismi.letterbox.repository;

import com.luismi.letterbox.entities.Pelicula;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PeliculaRepository extends MongoRepository<Pelicula, String> {

    List<Pelicula> findByTituloContainingIgnoreCase(String titulo);
    List<Pelicula> findByGeneroIgnoreCase(String genero);
}