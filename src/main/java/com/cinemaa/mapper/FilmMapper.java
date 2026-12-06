package com.cinemaa.mapper;


import com.cinemaa.dto.FilmDTO;
import com.cinemaa.model.Film;
import org.springframework.stereotype.Component;

@Component
public class FilmMapper {
    public FilmDTO toDTO(Film film) {
        if (film == null) {
            return null;
        }
        FilmDTO dto = new FilmDTO();
        dto.setId(film.getId());
        dto.setTitre(film.getTitre());
        dto.setRealisateur(film.getRealisateur());
        dto.setDuree(film.getDuree());
        dto.setGenre(film.getGenre());
        dto.setDateSortie(film.getDateSortie());
        dto.setSynopsis(film.getSynopsis());
        return dto;
    }
    public Film toEntity(FilmDTO dto) {
        if (dto == null) {
            return null;
        }
        Film film = new Film();
        film.setId(dto.getId());
        film.setTitre(dto.getTitre());
        film.setRealisateur(dto.getRealisateur());
        film.setDuree(dto.getDuree());
        film.setGenre(dto.getGenre());
        film.setDateSortie(dto.getDateSortie());
        film.setSynopsis(dto.getSynopsis());
        return film;
    }
}
