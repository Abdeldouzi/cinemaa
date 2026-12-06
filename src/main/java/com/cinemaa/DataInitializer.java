package com.cinemaa;


import com.cinemaa.dto.FilmDTO;
import com.cinemaa.dto.SalleDTO;
import com.cinemaa.dto.SeanceDTO;
import com.cinemaa.service.FilmService;
import com.cinemaa.service.SalleService;
import com.cinemaa.service.SeanceService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Configuration
public class DataInitializer {

    @Bean
    CommandLineRunner initDatabase(
            FilmService filmService,
            SalleService salleService,
            SeanceService seanceService) {

        return args -> {

            FilmDTO f1 = new FilmDTO();
            f1.setTitre("Dune : Deuxième Partie");
            f1.setRealisateur("Denis Villeneuve");
            f1.setDuree(166);
            f1.setGenre("Science-fiction");
            f1.setDateSortie(LocalDate.of(2024, 2, 28));
            f1.setSynopsis("Paul Atréides s'unit aux Fremen pour venger sa famille et sauver Arrakis.");
            f1 = filmService.ajouterFilm(f1);

            FilmDTO f2 = new FilmDTO();
            f2.setTitre("Oppenheimer");
            f2.setRealisateur("Christopher Nolan");
            f2.setDuree(180);
            f2.setGenre("Drame");
            f2.setDateSortie(LocalDate.of(2023, 7, 19));
            f2.setSynopsis("L'histoire de J. Robert Oppenheimer et de la création de la bombe atomique.");
            f2 = filmService.ajouterFilm(f2);

            FilmDTO f3 = new FilmDTO();
            f3.setTitre("Intouchables");
            f3.setRealisateur("Olivier Nakache");
            f3.setDuree(112);
            f3.setGenre("Comédie");
            f3.setDateSortie(LocalDate.of(2011, 11, 2));
            f3.setSynopsis("L'amitié inattendue entre un riche tétraplégique et son aide à domicile.");
            f3 = filmService.ajouterFilm(f3);

            FilmDTO f4 = new FilmDTO();
            f4.setTitre("Spider-Man : Across the Spider-Verse");
            f4.setRealisateur("Joaquim Dos Santos");
            f4.setDuree(140);
            f4.setGenre("Animation");
            f4.setDateSortie(LocalDate.of(2023, 6, 2));
            f4.setSynopsis("Miles Morales traverse le multivers pour sauver ses proches.");
            f4 = filmService.ajouterFilm(f4);

            FilmDTO f5 = new FilmDTO();
            f5.setTitre("John Wick : Chapter 4");
            f5.setRealisateur("Chad Stahelski");
            f5.setDuree(169);
            f5.setGenre("Action");
            f5.setDateSortie(LocalDate.of(2023, 3, 22));
            f5.setSynopsis("John Wick affronte la Haute Table dans un combat final pour sa liberté.");
            f5 = filmService.ajouterFilm(f5);

            SalleDTO s1 = new SalleDTO();
            s1.setNom("Grande Salle");
            s1.setCapacite(300);
            s1.setEquipement("IMAX");
            s1 = salleService.ajouterSalle(s1);

            SalleDTO s2 = new SalleDTO();
            s2.setNom("Salle Lumière");
            s2.setCapacite(150);
            s2.setEquipement("Dolby Atmos");
            s2 = salleService.ajouterSalle(s2);

            SalleDTO s3 = new SalleDTO();
            s3.setNom("Salle Studio");
            s3.setCapacite(80);
            s3.setEquipement("Standard");
            s3 = salleService.ajouterSalle(s3);
            
            LocalDateTime aujourdhui = LocalDateTime.now().plusHours(3);
            LocalDateTime demain = LocalDate.now().plusDays(1).atTime(14, 0);
            LocalDateTime apresDemain = LocalDate.now().plusDays(2).atTime(18, 30);

            SeanceDTO seance1 = new SeanceDTO();
            seance1.setFilmId(f1.getId());
            seance1.setSalleId(s1.getId());
            seance1.setDateHeureDebut(aujourdhui);
            seance1.setTarif(14.50);
            seanceService.ajouterSeance(seance1);

            SeanceDTO seance2 = new SeanceDTO();
            seance2.setFilmId(f2.getId());
            seance2.setSalleId(s2.getId());
            seance2.setDateHeureDebut(aujourdhui.plusMinutes(30));
            seance2.setTarif(12.00);
            seanceService.ajouterSeance(seance2);

            SeanceDTO seance3 = new SeanceDTO();
            seance3.setFilmId(f3.getId());
            seance3.setSalleId(s3.getId());
            seance3.setDateHeureDebut(demain);
            seance3.setTarif(9.50);
            seanceService.ajouterSeance(seance3);

            SeanceDTO seance4 = new SeanceDTO();
            seance4.setFilmId(f4.getId());
            seance4.setSalleId(s1.getId());
            seance4.setDateHeureDebut(demain.plusHours(4));
            seance4.setTarif(11.00);
            seanceService.ajouterSeance(seance4);

            SeanceDTO seance5 = new SeanceDTO();
            seance5.setFilmId(f5.getId());
            seance5.setSalleId(s2.getId());
            seance5.setDateHeureDebut(apresDemain);
            seance5.setTarif(13.00);
            seanceService.ajouterSeance(seance5);

            SeanceDTO seance6 = new SeanceDTO();
            seance6.setFilmId(f1.getId());
            seance6.setSalleId(s3.getId());
            seance6.setDateHeureDebut(apresDemain.plusHours(3));
            seance6.setTarif(10.50);
            seanceService.ajouterSeance(seance6);

            System.out.println("-> Base H2 pré-remplie avec succès ("
                    + filmService.getAllFilm().size() + " films, "
                    + salleService.getAllSalles().size() + " salles, "
                    + seanceService.getAllSeances().size() + " séances).");
            System.out.println("-> Interface Web accessible sur : http://localhost:8080/");
        };
    }
}
