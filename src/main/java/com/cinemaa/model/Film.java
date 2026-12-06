package com.cinemaa.model;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import com.fasterxml.jackson.annotation.JsonIgnore;

@Entity
@Table(name = "films")
public class Film {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String titre;
    private String realisateur;
    private Integer duree;
    private String genre;
    private LocalDate dateSortie;
    @Column(columnDefinition = "TEXT")
    private String synopsis;

    @JsonIgnore
    @OneToMany(mappedBy = "film")
    private List<Seance> seances = new ArrayList<>();

    public Film() {
    }
    public Film(String titre, String realisateur, Integer duree, String genre,
                java.time.LocalDate dateSortie, String synopsis) {
        this.titre = titre;
        this.realisateur = realisateur;
        this.duree = duree;
        this.genre = genre;
        this.dateSortie = dateSortie;
        this.synopsis = synopsis;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getTitre() { return titre; }
    public void setTitre(String titre) { this.titre = titre; }

    public String getRealisateur() { return realisateur; }
    public void setRealisateur(String realisateur) { this.realisateur = realisateur; }

    public Integer getDuree() { return duree; }
    public void setDuree(Integer duree) { this.duree = duree; }

    public String getGenre() { return genre; }
    public void setGenre(String genre) { this.genre = genre; }

    public java.time.LocalDate getDateSortie() { return dateSortie; }
    public void setDateSortie(java.time.LocalDate dateSortie) { this.dateSortie = dateSortie; }

    public String getSynopsis() { return synopsis; }
    public void setSynopsis(String synopsis) { this.synopsis = synopsis; }

    public List<Seance> getSeances() { return seances; }
    public void setSeances(List<Seance> seances) { this.seances = seances; }

    @Override
    public String toString() {
        return "Film{id=" + id + ", titre='" + titre + "', realisateur='" + realisateur
                + "', duree=" + duree + ", genre='" + genre + "'}";
    }

}
