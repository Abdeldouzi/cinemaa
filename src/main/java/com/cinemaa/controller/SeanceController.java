package com.cinemaa.controller;


import com.cinemaa.dto.SeanceDTO;
import com.cinemaa.service.SeanceService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/seances")
public class SeanceController {

    private final SeanceService seanceService;

    public SeanceController(SeanceService seanceService) {
        this.seanceService = seanceService;
    }

    @GetMapping
    public ResponseEntity<List<SeanceDTO>> getSeances(
            @RequestParam(value = "salleId", required = false) Long salleId,
            @RequestParam(value = "filmId", required = false) Long filmId) {
        if (salleId != null || filmId != null) {
            return ResponseEntity.ok(seanceService.getSeancesFiltrees(salleId, filmId));
        }
        return ResponseEntity.ok(seanceService.getAllSeances());
    }
    @GetMapping("/{id}")
    public ResponseEntity<SeanceDTO> getSeanceById(@PathVariable("id") Long id) {
        return ResponseEntity.ok(seanceService.getSeanceById(id));
    }
    @PostMapping
    public ResponseEntity<?> ajouterSeance(@Valid @RequestBody SeanceDTO dto) {
        try {
            return ResponseEntity.status(HttpStatus.CREATED).body(seanceService.ajouterSeance(dto));
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(Map.of("erreur", e.getMessage()));
        }
    }
    @PutMapping("/{id}")
    public ResponseEntity<?> modifierSeance(
            @PathVariable("id") Long id,
            @Valid @RequestBody SeanceDTO dto) {
        try {
            return ResponseEntity.ok(seanceService.modifierSeance(id, dto));
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(Map.of("erreur", e.getMessage()));
        }
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> supprimerSeance(@PathVariable("id") Long id) {
        seanceService.supprimerSeance(id);
        return ResponseEntity.noContent().build();
    }
}
