package com.cinemaa.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "seances")
public class Seance {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "film_id", nullable = false)
    private Film film;

    @ManyToOne
    @JoinColumn(name = "salle_id", nullable = false)
    private Salle salle;
    private LocalDateTime dateHeureDebut;
    private Double tarif;

    public Seance() {
    }
    public Seance(Film film, Salle salle, LocalDateTime dateHeureDebut, Double tarif) {
        this.film = film;
        this.salle = salle;
        this.dateHeureDebut = dateHeureDebut;
        this.tarif = tarif;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Film getFilm() { return film; }
    public void setFilm(Film film) { this.film = film; }

    public Salle getSalle() { return salle; }
    public void setSalle(Salle salle) { this.salle = salle; }

    public LocalDateTime getDateHeureDebut() { return dateHeureDebut; }
    public void setDateHeureDebut(LocalDateTime dateHeureDebut) {
        this.dateHeureDebut = dateHeureDebut;
    }

    public Double getTarif() { return tarif; }
    public void setTarif(Double tarif) { this.tarif = tarif; }

    @Override
    public String toString() {
        return "Seance{id=" + id + ", film=" + film.getTitre()
                + ", salle=" + salle.getNom()
                + ", dateHeureDebut=" + dateHeureDebut
                + ", tarif=" + tarif + "}";
    }
}
