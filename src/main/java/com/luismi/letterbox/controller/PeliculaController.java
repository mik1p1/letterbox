//CONTROLADOR REST PARA LA COLECCION PELICULAS
package com.luismi.letterbox.controller;

import com.luismi.letterbox.dto.PeliculaResumenDTO;
import com.luismi.letterbox.entities.Pelicula;
import com.luismi.letterbox.entities.Valoracion;
import com.luismi.letterbox.repository.PeliculaRepository;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/api/peliculas")
public class PeliculaController {

    @Autowired
    private PeliculaRepository peliculaRepository;

    //GET /api/peliculas
    @GetMapping
    public List<Pelicula> listar() {
        return peliculaRepository.findAll();
    }

    //GET /api/peliculas/resumen
    @GetMapping("/resumen")
    public List<PeliculaResumenDTO> resumen() {
        return peliculaRepository.findAll().stream()
                .map(p -> new PeliculaResumenDTO(
                        p.getTitulo(),
                        p.getDirector(),
                        p.getAnio(),
                        p.getValoraciones().stream()
                                .mapToInt(Valoracion::getPuntuacion)
                                .average()
                                .orElse(0.0)
                ))
                .toList();
    }

    //GET /api/peliculas/{id}
    @GetMapping("/{id}")
    public ResponseEntity<Pelicula> obtener(@PathVariable String id) {
        return peliculaRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    //GET /api/peliculas?titulo=
    @GetMapping(params = "titulo")
    public List<Pelicula> buscarPorTitulo(@RequestParam String titulo) {
        return peliculaRepository.findByTituloContainingIgnoreCase(titulo);
    }

    //GET /api/peliculas?genero=
    @GetMapping(params = "genero")
    public List<Pelicula> buscarPorGenero(@RequestParam String genero) {
        return peliculaRepository.findByGeneroIgnoreCase(genero);
    }

    //POST /api/peliculas
    @PostMapping
    public Pelicula insertar(@Valid @RequestBody Pelicula pelicula) {
        return peliculaRepository.save(pelicula);
    }

    //PUT /api/peliculas/{id}
    @PutMapping("/{id}")
    public ResponseEntity<Pelicula> modificar(@PathVariable String id, @RequestBody Pelicula datos) {
        return peliculaRepository.findById(id)
                .map(pelicula -> {
                    pelicula.setTitulo(datos.getTitulo());
                    pelicula.setDirector(datos.getDirector());
                    pelicula.setAnio(datos.getAnio());
                    pelicula.setGenero(datos.getGenero());
                    return ResponseEntity.ok(peliculaRepository.save(pelicula));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    //DELETE /api/peliculas/{id}
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> borrar(@PathVariable String id) {
        return peliculaRepository.findById(id)
                .map(pelicula -> {
                    peliculaRepository.delete(pelicula);
                    return ResponseEntity.noContent().<Void>build();
                })
                .orElse(ResponseEntity.notFound().build());
    }

    //POST /api/peliculas/{id}/valoraciones
    @PostMapping("/{id}/valoraciones")
    public ResponseEntity<Pelicula> añadirValoracion(@PathVariable String id, @Valid @RequestBody Valoracion valoracion) {
        return peliculaRepository.findById(id)
                .map(pelicula -> {
                    pelicula.getValoraciones().add(valoracion);
                    return ResponseEntity.ok(peliculaRepository.save(pelicula));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    //DELETE /api/peliculas/{id}/valoraciones/{usuario}
    @DeleteMapping("/{id}/valoraciones/{usuario}")
    public ResponseEntity<Pelicula> borrarValoracion(@PathVariable String id, @PathVariable String usuario) {
        return peliculaRepository.findById(id)
                .map(pelicula -> {
                    pelicula.getValoraciones().removeIf(v -> v.getUsuario().equals(usuario));
                    return ResponseEntity.ok(peliculaRepository.save(pelicula));
                })
                .orElse(ResponseEntity.notFound().build());
    }
}