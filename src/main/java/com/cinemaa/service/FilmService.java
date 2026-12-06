package com.cinemaa.service;


import com.cinemaa.dto.FilmDTO;
import com.cinemaa.mapper.FilmMapper;
import com.cinemaa.model.Film;
import com.cinemaa.repository.FilmRepository;
import com.cinemaa.repository.SeanceRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;


@Service
@Transactional
public class FilmService {
    private final FilmRepository filmRepository;
    private final SeanceRepository seanceRepository;
    private final FilmMapper filmMapper;
    public FilmService(FilmRepository filmRepo, SeanceRepository seanceRepository, FilmMapper filmMapper) {
        this.filmRepository = filmRepo;
        this.seanceRepository = seanceRepository;
        this.filmMapper = filmMapper;
    }
    public List<FilmDTO> getAllFilm() {
        return filmRepository.findAll()
                .stream()
                .map(filmMapper::toDTO)
                .toList();
    }
    public FilmDTO getFilmById(Long id) {
        Film film = filmRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Film introuvable : " + id));
        return filmMapper.toDTO(film);
    }
    public FilmDTO ajouterFilm(FilmDTO dto) {
        if (dto.getTitre() == null || dto.getTitre().isBlank()) {
            throw new IllegalArgumentException("Le titre du film est obligatoire");
        }

        Film film = filmMapper.toEntity(dto);
        Film sauvegarde = filmRepository.save(film);
        return filmMapper.toDTO(sauvegarde);
    }
    public FilmDTO modifierFilm(Long id, FilmDTO dto) {
        Film existant = filmRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Film introuvable : " + id));
        if (dto.getTitre() != null) {
            existant.setTitre(dto.getTitre());
        }
        if (dto.getRealisateur() != null) {
            existant.setRealisateur(dto.getRealisateur());
        }
        if (dto.getDuree() != null) {
            existant.setDuree(dto.getDuree());
        }
        if (dto.getDateSortie() != null) {
            existant.setDateSortie(dto.getDateSortie());
        }
        if (dto.getSynopsis() != null) {
            existant.setSynopsis(dto.getSynopsis());
        }
        if (dto.getGenre() != null) {
            existant.setGenre(dto.getGenre());
        }
        Film s = filmRepository.save(existant);
        return filmMapper.toDTO(s);
    }
    public void supprimerFilm(Long id) {
        if (!filmRepository.existsById(id)) {
            throw new RuntimeException("Film introuvable : " + id);
        }
        if (seanceRepository.existsByFilmId(id)) {
            throw new IllegalArgumentException(
                    "Impossible de supprimer ce film : des séances y sont encore associées"
            );
        }
        filmRepository.deleteById(id);
    }
    public List<FilmDTO> rechercherParTitreOuGenre(String motCle) {
        List<Film> parTitre = filmRepository.findByTitreContainingIgnoreCase(motCle);
        List<Film> parGenre = filmRepository.findByGenreContainingIgnoreCase(motCle);

        List<FilmDTO> resultats = new java.util.ArrayList<>();
        List<Long> idsAjoutes = new java.util.ArrayList<>();

        for (Film film : parTitre) {
            resultats.add(filmMapper.toDTO(film));
            idsAjoutes.add(film.getId());
        }
        for (Film film : parGenre) {
            if (!idsAjoutes.contains(film.getId())) {
                resultats.add(filmMapper.toDTO(film));
                idsAjoutes.add(film.getId());
            }
        }
        return resultats;
    }
}


