package com.cinemaa.dto;

import jakarta.validation.constraints.*;

public class SalleDTO {
    private Long id;
    @NotBlank(message = "Le nom de la salle est obligatoire")
    private String nom;
    @NotNull(message = "La capacité est obligatoire")
    @Min(value = 1, message = "La capacité doit être supérieure à 0")
    @Max(value = 1000, message = "La capacité ne peut pas dépasser 150 places")
    private Integer capacite;
    @NotBlank(message = "L'équipement est obligatoire")
    private String equipement;

    public SalleDTO() {
    }
    public SalleDTO(Long id, String nom, Integer capacite, String equipement) {
        this.id = id;
        this.nom = nom;
        this.capacite = capacite;
        this.equipement = equipement;
    }
    public Long getId() {
        return id;
    }
    public void setId(Long id) {
        this.id = id;
    }

    public String getNom() {
        return nom;
    }
    public void setNom(String nom) {
        this.nom = nom;
    }

    public Integer getCapacite() {
        return capacite;
    }
    public void setCapacite(Integer capacite) {
        this.capacite = capacite;
    }

    public String getEquipement() {
        return equipement;
    }
    public void setEquipement(String equipement) {
        this.equipement = equipement;
    }
}

