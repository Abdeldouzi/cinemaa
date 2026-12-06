package com.cinemaa.mapper;


import com.cinemaa.dto.SeanceDTO;
import com.cinemaa.model.Seance;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Component
public class SeanceMapper {

    private static final int BATTEMENT_MINUTES = 15;

    public SeanceDTO toDTO(Seance seance) {
        if (seance == null) {
            return null;
        }

        SeanceDTO dto = new SeanceDTO();
        dto.setId(seance.getId());
        dto.setDateHeureDebut(seance.getDateHeureDebut());
        dto.setTarif(seance.getTarif());

        if (seance.getFilm() != null) {
            dto.setFilmId(seance.getFilm().getId());
            dto.setFilmTitre(seance.getFilm().getTitre());
            if (seance.getDateHeureDebut() != null && seance.getFilm().getDuree() != null) {
                dto.setDateHeureFin(
                        seance.getDateHeureDebut()
                                .plusMinutes(seance.getFilm().getDuree())
                                .plusMinutes(BATTEMENT_MINUTES)
                );
            }
        }

        if (seance.getSalle() != null) {
            dto.setSalleId(seance.getSalle().getId());
            dto.setSalleNom(seance.getSalle().getNom());
        }

        return dto;
    }

    public LocalDateTime calculerFin(LocalDateTime debut, Integer dureeFilm) {
        return debut.plusMinutes(dureeFilm).plusMinutes(BATTEMENT_MINUTES);
    }
}
