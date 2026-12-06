package com.cinemaa.dto;


import jakarta.validation.constraints.*;
import java.time.LocalDate;

public class FilmDTO {
    private Long id;
    @NotBlank(message = "Le titre est obligatoire")
    private String titre;
    @NotBlank(message = "Le réalisateur est obligatoire")
    private String realisateur;
    @NotNull(message = "La durée est obligatoire")
    @Min(value = 1, message = "La durée doit être supérieure à 0 minute")
    @Max(value = 500, message = "La durée ne peut pas dépasser 350 minutes")
    private Integer duree;
    @NotBlank(message = "Le genre est obligatoire")
    private String genre;
    @NotNull(message = "La date de sortie est obligatoire")
    private LocalDate dateSortie;
    @NotBlank(message = "Le synopsis est obligatoire")
    private String synopsis;
    public FilmDTO() {
    }
    public FilmDTO(Long id, String titre, String realisateur, Integer duree,
                   String genre, LocalDate dateSortie, String synopsis) {
        this.id = id;
        this.titre = titre;
        this.realisateur = realisateur;
        this.duree = duree;
        this.genre = genre;
        this.dateSortie = dateSortie;
        this.synopsis = synopsis;
    }
    public Long getId() {
        return id;
    }
    public void setId(Long id) {
        this.id = id;
    }

    public String getTitre() {
        return titre;
    }
    public void setTitre(String titre) {
        this.titre = titre;
    }

    public String getRealisateur() {
        return realisateur;
    }
    public void setRealisateur(String realisateur) {
        this.realisateur = realisateur;
    }

    public Integer getDuree() {
        return duree;
    }
    public void setDuree(Integer duree) {
        this.duree = duree;
    }

    public String getGenre() {
        return genre;
    }
    public void setGenre(String genre) {
        this.genre = genre;
    }

    public LocalDate getDateSortie() {
        return dateSortie;
    }
    public void setDateSortie(LocalDate dateSortie) {
        this.dateSortie = dateSortie;
    }

    public String getSynopsis() {
        return synopsis;
    }
    public void setSynopsis(String synopsis) {
        this.synopsis = synopsis;
    }
}
