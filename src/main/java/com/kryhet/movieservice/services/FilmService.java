package com.kryhet.movieservice.services;

import com.kryhet.movieservice.model.Film;
import com.kryhet.movieservice.repositories.FilmRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class FilmService {

    private final FilmRepository filmRepository;

    public FilmService(FilmRepository filmRepository) {
        this.filmRepository = filmRepository;
    }

    public List<Film> getAllFilms() {
        return filmRepository.findAll();
    }

    public Film getFilmById(Long id) {
        return filmRepository.findById(id).orElse(null);
    }

    public Film createFilm(Film film) {
        Long nextId = filmRepository.findAll().stream()
                .mapToLong(Film::getId)
                .max()
                .orElse(0L) + 1;
        film.setId(nextId);
        return filmRepository.save(film);
    }

    public Film updateFilm(Long id, Film updatedFilm) {
        Film existingFilm = filmRepository.findById(id).orElse(null);
        if (existingFilm == null) {
            return null;
        }
        existingFilm.setTitle(updatedFilm.getTitle());
        existingFilm.setCategory(updatedFilm.getCategory());
        return filmRepository.save(existingFilm);
    }

    public void deleteFilm(Long id) {
        filmRepository.deleteById(id);
    }
}
