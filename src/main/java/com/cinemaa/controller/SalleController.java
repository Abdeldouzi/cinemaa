package com.cinemaa.controller;


import com.cinemaa.dto.SalleDTO;
import com.cinemaa.service.SalleService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;
@RestController
@RequestMapping("/api/salles")
public class SalleController {
    private final SalleService salleService;
    public SalleController(SalleService salleService) {
        this.salleService = salleService;
    }
    @GetMapping
    public ResponseEntity<List<SalleDTO>> getAllSalles() {
        return ResponseEntity.ok(salleService.getAllSalles());
    }
    @GetMapping("/{id}")
    public ResponseEntity<SalleDTO> getSalleById(@PathVariable("id") Long id) {
        return ResponseEntity.ok(salleService.getSalleById(id));
    }
    @PostMapping
    public ResponseEntity<SalleDTO> ajouterSalle(
            @Valid @RequestBody SalleDTO salleDTO) {
        SalleDTO nouvelleSalle = salleService.ajouterSalle(salleDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(nouvelleSalle);
    }
    @PutMapping("/{id}")
    public ResponseEntity<SalleDTO> modifierSalle(
            @PathVariable("id") Long id,
            @Valid @RequestBody SalleDTO salleDTO) {
        return ResponseEntity.ok(salleService.modifierSalle(id, salleDTO));
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<?> supprimerSalle(@PathVariable("id") Long id) {
        try {
            salleService.supprimerSalle(id);
            return ResponseEntity.noContent().build();
        } catch (IllegalArgumentException erreur) {
            return ResponseEntity.badRequest().body(Map.of("erreur", erreur.getMessage()));
        }
    }
    @GetMapping("/recherche/nom")
    public ResponseEntity<List<SalleDTO>> rechercherParNom(
            @RequestParam("nom") String nom) {
        return ResponseEntity.ok(salleService.rechercherParNom(nom));
    }
    @GetMapping("/recherche/equipement")
    public ResponseEntity<List<SalleDTO>> rechercherParEquipement(
            @RequestParam("equipement") String equipement) {
        return ResponseEntity.ok(salleService.rechercherParEquipement(equipement));
    }
}
