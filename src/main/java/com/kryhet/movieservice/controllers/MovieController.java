package com.kryhet.movieservice.controllers;

import com.kryhet.movieservice.model.Film;
import com.kryhet.movieservice.services.FilmService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/")
public class MovieController {
    private final FilmService filmService;

    public MovieController(FilmService filmService) {
        this.filmService = filmService;
    }

    @GetMapping("/movies")
    public ResponseEntity<List<Film>> getModel() {
        return ResponseEntity.ok(filmService.getAllFilms());
    }

    @GetMapping("/movies/{id}")
    public ResponseEntity<Film> getFilmById(@PathVariable Long id) {
        Film film = filmService.getFilmById(id);
        if (film == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(film);
    }

    @PostMapping("/movies")
    public ResponseEntity<Film> createFilm(@RequestBody Film film) {
        Film createdFilm = filmService.createFilm(film);
        return ResponseEntity.status(201).body(createdFilm);
    }
    
    @PutMapping("/movies/{id}")
    public ResponseEntity<Film> updateFilm(@PathVariable Long id, @RequestBody Film updatedFilm) {
        Film film = filmService.updateFilm(id, updatedFilm);
        if (film == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(film);
    }

    @DeleteMapping("/movies/{id}")
    public ResponseEntity<Void> deleteFilm(@PathVariable Long id) {
        filmService.deleteFilm(id);
        return ResponseEntity.noContent().build();
    }

}
