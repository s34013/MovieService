package com.kryhet.movieservice.repositories;

import com.kryhet.movieservice.model.Film;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;


@Repository
public class FilmRepository {

    private final List<Film> films = new ArrayList<>(List.of(
            new Film("The Shawshank Redemption", "Akcja", 1L),
            new Film("The Godfather", "Psychologiczne", 2L),
            new Film("The Dark Knight", "Akcja", 3L)
    ));

    public List<Film> findAll() {
        return new ArrayList<>(films);
    }

    public Optional<Film> findById(Long id) {
        return films.stream()
                .filter(film -> film.getId().equals(id))
                .findFirst();
    }

    public Film save(Film film) {
        if (film.getId() != null) {
            findById(film.getId()).ifPresent(f -> films.remove(f));
        }
        films.add(film);
        return film;
    }

    public void deleteById(Long id) {
        films.removeIf(film -> film.getId().equals(id));
    }
}
