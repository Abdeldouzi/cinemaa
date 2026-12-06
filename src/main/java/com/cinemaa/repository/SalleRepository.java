package com.cinemaa.repository;

import com.cinemaa.model.Salle;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface SalleRepository extends JpaRepository<Salle, Long> {
    List<Salle> findByNomContainingIgnoreCase(String nom);
    List<Salle> findByEquipementContainingIgnoreCase(String equipement);
}
