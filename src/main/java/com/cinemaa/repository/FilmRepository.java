package com.cinemaa.repository;

import com.cinemaa.model.Film;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface FilmRepository extends JpaRepository<Film, Long> {
    List<Film> findByTitreContainingIgnoreCase(String titre);
    List<Film> findByGenreContainingIgnoreCase(String genre);
    List<Film> findByRealisateur(String Realisateur);
}