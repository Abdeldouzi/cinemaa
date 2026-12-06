package com.cinemaa.controller;


import com.cinemaa.dto.FilmDTO;
import com.cinemaa.service.FilmService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;
@RestController
@RequestMapping("/api/films")

public class FilmController {
    private final FilmService filmService;
    public FilmController(FilmService filmService){
        this.filmService = filmService;
    }
    @GetMapping
    public ResponseEntity<List<FilmDTO>> getAllFilms() {
        return ResponseEntity.ok(filmService.getAllFilm());
    }
    @GetMapping("/{id}")
    public ResponseEntity<FilmDTO> getFilmById(@PathVariable("id") Long id) {
        return ResponseEntity.ok(filmService.getFilmById(id));
    }
    @PostMapping
    public ResponseEntity<FilmDTO> ajouterFilm(@Valid @RequestBody FilmDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(filmService.ajouterFilm(dto));
    }
    @PutMapping("/{id}")
    public ResponseEntity<FilmDTO> modifierLivre(@PathVariable("id") Long id, @Valid @RequestBody FilmDTO dto) {
        return ResponseEntity.ok(filmService.modifierFilm(id, dto));
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<?> supprimerFilm(@PathVariable("id") Long id) {
        try {
            filmService.supprimerFilm(id);
            return ResponseEntity.noContent().build();
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(Map.of("erreur", e.getMessage()));
        }
    }
    @GetMapping("/recherche")
    public ResponseEntity<List<FilmDTO>> rechercherParTitreOuGenre(@RequestParam("titre") String titre) {
        return ResponseEntity.ok(filmService.rechercherParTitreOuGenre(titre));
    }
}
