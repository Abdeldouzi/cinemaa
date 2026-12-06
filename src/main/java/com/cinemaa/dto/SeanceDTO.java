package com.cinemaa.dto;

import jakarta.validation.constraints.*;
import java.time.LocalDateTime;

public class SeanceDTO {
    private Long id;
    @NotNull(message = "Le film est obligatoire")
    private Long filmId;
    @NotNull(message = "La salle est obligatoire")
    private Long salleId;
    @NotNull(message = "La date et l'heure de début sont obligatoires")
    private LocalDateTime dateHeureDebut;
    @NotNull(message = "Le tarif est obligatoire")
    @DecimalMin(value = "0.0", inclusive = false, message = "Le tarif doit être supérieur à 0")
    private Double tarif;
    private String filmTitre;
    private String salleNom;
    private LocalDateTime dateHeureFin;

    public SeanceDTO() {
    }

    public Long getId() {
        return id;
    }
    public void setId(Long id) {
        this.id = id;
    }

    public Long getFilmId() {
        return filmId;
    }
    public void setFilmId(Long filmId) {
        this.filmId = filmId;
    }

    public Long getSalleId() {
        return salleId;
    }
    public void setSalleId(Long salleId) {
        this.salleId = salleId;
    }

    public LocalDateTime getDateHeureDebut() {
        return dateHeureDebut;
    }
    public void setDateHeureDebut(LocalDateTime dateHeureDebut) {
        this.dateHeureDebut = dateHeureDebut;
    }

    public Double getTarif() {
        return tarif;
    }
    public void setTarif(Double tarif) {
        this.tarif = tarif;
    }

    public String getFilmTitre() {
        return filmTitre;
    }
    public void setFilmTitre(String filmTitre) {
        this.filmTitre = filmTitre;
    }

    public String getSalleNom() {
        return salleNom;
    }
    public void setSalleNom(String salleNom) {
        this.salleNom = salleNom;
    }

    public LocalDateTime getDateHeureFin() {
        return dateHeureFin;
    }
    public void setDateHeureFin(LocalDateTime dateHeureFin) {
        this.dateHeureFin = dateHeureFin;
    }
}
