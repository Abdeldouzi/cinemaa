package com.cinemaa.service;


import com.cinemaa.dto.SeanceDTO;
import com.cinemaa.mapper.SeanceMapper;
import com.cinemaa.model.Film;
import com.cinemaa.model.Salle;
import com.cinemaa.model.Seance;
import com.cinemaa.repository.FilmRepository;
import com.cinemaa.repository.SalleRepository;
import com.cinemaa.repository.SeanceRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
@Transactional
public class SeanceService {

    private final SeanceRepository seanceRepository;
    private final FilmRepository filmRepository;
    private final SalleRepository salleRepository;
    private final SeanceMapper seanceMapper;

    public SeanceService(
            SeanceRepository seanceRepository,
            FilmRepository filmRepository,
            SalleRepository salleRepository,
            SeanceMapper seanceMapper) {
        this.seanceRepository = seanceRepository;
        this.filmRepository = filmRepository;
        this.salleRepository = salleRepository;
        this.seanceMapper = seanceMapper;
    }

    public List<SeanceDTO> getAllSeances() {
        return seanceRepository.findAll()
                .stream()
                .map(seanceMapper::toDTO)
                .toList();
    }

    public List<SeanceDTO> getSeancesFiltrees(Long salleId, Long filmId) {
        List<Seance> seances;

        if (salleId != null && filmId != null) {
            seances = seanceRepository.findBySalleIdAndFilmId(salleId, filmId);
        } else if (salleId != null) {
            seances = seanceRepository.findBySalleId(salleId);
        } else if (filmId != null) {
            seances = seanceRepository.findByFilmId(filmId);
        } else {
            seances = seanceRepository.findAll();
        }

        return seances.stream()
                .map(seanceMapper::toDTO)
                .toList();
    }

    public SeanceDTO getSeanceById(Long id) {
        Seance seance = seanceRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Séance introuvable : " + id));
        return seanceMapper.toDTO(seance);
    }

    public SeanceDTO ajouterSeance(SeanceDTO dto) {
        Film film = filmRepository.findById(dto.getFilmId())
                .orElseThrow(() -> new IllegalArgumentException("Film introuvable"));
        Salle salle = salleRepository.findById(dto.getSalleId())
                .orElseThrow(() -> new IllegalArgumentException("Salle introuvable"));

        verifierDatePassee(dto.getDateHeureDebut());
        verifierChevauchement(salle.getId(), film.getDuree(), dto.getDateHeureDebut(), null);

        Seance seance = new Seance();
        seance.setFilm(film);
        seance.setSalle(salle);
        seance.setDateHeureDebut(dto.getDateHeureDebut());
        seance.setTarif(dto.getTarif());

        Seance sauvegarde = seanceRepository.save(seance);
        return seanceMapper.toDTO(sauvegarde);
    }

    public SeanceDTO modifierSeance(Long id, SeanceDTO dto) {
        Seance existante = seanceRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Séance introuvable : " + id));

        Film film = filmRepository.findById(dto.getFilmId())
                .orElseThrow(() -> new IllegalArgumentException("Film introuvable"));
        Salle salle = salleRepository.findById(dto.getSalleId())
                .orElseThrow(() -> new IllegalArgumentException("Salle introuvable"));

        verifierChevauchement(salle.getId(), film.getDuree(), dto.getDateHeureDebut(), id);

        existante.setFilm(film);
        existante.setSalle(salle);
        existante.setDateHeureDebut(dto.getDateHeureDebut());
        existante.setTarif(dto.getTarif());

        Seance sauvegarde = seanceRepository.save(existante);
        return seanceMapper.toDTO(sauvegarde);
    }

    public void supprimerSeance(Long id) {
        if (!seanceRepository.existsById(id)) {
            throw new RuntimeException("Séance introuvable : " + id);
        }
        seanceRepository.deleteById(id);
    }

    private void verifierDatePassee(LocalDateTime dateHeureDebut) {
        if (dateHeureDebut.isBefore(LocalDateTime.now())) {
            throw new IllegalArgumentException("Impossible de programmer une séance à une date/heure déjà passée");
        }
    }
    private void verifierChevauchement(Long salleId, Integer dureeFilm, LocalDateTime debut, Long seanceIdIgnoree) {
        LocalDateTime fin = seanceMapper.calculerFin(debut, dureeFilm);
        List<Seance> seancesSalle = seanceRepository.findBySalleId(salleId);

        for (Seance autre : seancesSalle) {
            if (seanceIdIgnoree != null && autre.getId().equals(seanceIdIgnoree)) {
                continue;
            }
            LocalDateTime debutAutre = autre.getDateHeureDebut();
            LocalDateTime finAutre = seanceMapper.calculerFin(debutAutre, autre.getFilm().getDuree());
            boolean chevauche = debut.isBefore(finAutre) && fin.isAfter(debutAutre);
            if (chevauche) {
                throw new IllegalArgumentException(
                        "Chevauchement : la salle est déjà occupée sur ce créneau"
                );
            }
        }
    }
}
