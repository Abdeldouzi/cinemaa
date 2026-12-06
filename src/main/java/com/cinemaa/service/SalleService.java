package com.cinemaa.service;

import com.cinemaa.dto.SalleDTO;
import com.cinemaa.mapper.SalleMapper;
import com.cinemaa.model.Salle;
import com.cinemaa.repository.SalleRepository;
import com.cinemaa.repository.SeanceRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;


@Service
@Transactional
public class SalleService {
    private final SalleRepository salleRepository;
    private final SeanceRepository seanceRepository;
    private final SalleMapper salleMapper;
    public SalleService(SalleRepository salleRepo, SeanceRepository seanceRepository, SalleMapper salleMapper) {
        this.salleRepository = salleRepo;
        this.seanceRepository = seanceRepository;
        this.salleMapper = salleMapper;
    }
    public List<SalleDTO> getAllSalles() {
        return salleRepository.findAll()
                .stream()
                .map(salleMapper::toDTO)
                .toList();
    }
    public SalleDTO getSalleById(Long id) {
        Salle salle = salleRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Salle introuvable : " + id));
        return salleMapper.toDTO(salle);
    }
    public SalleDTO ajouterSalle(SalleDTO dto) {
        if (dto.getNom() == null || dto.getNom().isBlank()) {
            throw new IllegalArgumentException("Le titre de la salle est obligatoire");
        }
        Salle salle = salleMapper.toEntity(dto);
        Salle sauvegarde = salleRepository.save(salle);
        return salleMapper.toDTO(sauvegarde);
    }
    public SalleDTO modifierSalle(Long id, SalleDTO dto) {
        Salle existant = salleRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Salle introuvable : " + id));
        if (dto.getNom() != null) {
            existant.setNom(dto.getNom());
        }
        if (dto.getCapacite() != null) {
            existant.setCapacite(dto.getCapacite());
        }
        if (dto.getEquipement() != null) {
            existant.setEquipement(dto.getEquipement());
        }
        Salle s = salleRepository.save(existant);
        return salleMapper.toDTO(s);
    }
    public void supprimerSalle(Long id) {
        if (!salleRepository.existsById(id)) {
            throw new RuntimeException("Salle introuvable : " + id);
        }
        if (seanceRepository.existsBySalleId(id)) {
            throw new IllegalArgumentException(
                    "Impossible de supprimer cette salle : des séances y sont encore associées"
            );
        }
        salleRepository.deleteById(id);
    }
    public List<SalleDTO> rechercherParNom(String nom) {
        return salleRepository.findByNomContainingIgnoreCase(nom)
                .stream()
                .map(salleMapper::toDTO)
                .toList();
    }
    public List<SalleDTO> rechercherParEquipement(String equipement) {
        return salleRepository.findByEquipementContainingIgnoreCase(equipement)
                .stream()
                .map(salleMapper::toDTO)
                .toList();
    }
}



