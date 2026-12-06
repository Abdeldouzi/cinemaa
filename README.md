# 🎬 Cinéma Lumière

**Cinéma Lumière** est une application web d'administration de cinéma, simple, moderne et intuitive. Elle permet de gérer le catalogue de films, les salles et toute la programmation des séances depuis une seule interface.

---

## 🌟 Fonctionnalités

### 1. Tableau de Bord
Visualisez l'activité du cinéma en un coup d'œil :
*   Nombre de **films**, de **salles** et de **séances** programmées.
*   Liste des **projections du jour** avec horaires et tarifs.

### 2. Gestion des Films
Constituez et faites vivre votre catalogue :
*   **Ajout, modification et suppression** de films.
*   Titre, réalisateur, durée, genre, date de sortie et synopsis.
*   **Recherche** par titre ou par genre.

### 3. Gestion des Salles
Configurez les salles du complexe :
*   Nom, **capacité** et **équipement** (Standard, 3D, IMAX, Dolby Atmos).
*   Affichage des salles sous forme de cartes.

### 4. Programmation des Séances
Organisez le planning des projections :
*   Choix du film, de la salle, de la date, de l'heure et du tarif.
*   **Heure de fin calculée automatiquement** (durée du film + 15 min de battement).
*   **Filtres** par salle et par film.

### 5. Gestion des Horaires
Les créneaux de chaque salle sont gérés automatiquement :
*   **Heure de début** choisie avec un sélecteur de date et d'heure.
*   **Heure de fin calculée** à partir de la durée du film, plus **15 minutes de battement** pour le nettoyage de la salle.
    *   *Exemple : Dune (166 min) à 20:47 → fin à 23:48.*
*   **Détection des chevauchements** : impossible de programmer deux séances dans la même salle sur des créneaux qui se croisent.
*   **Blocage des horaires passés** : une nouvelle séance doit commencer dans le futur.
*   **Projections du jour** affichées sur le tableau de bord, et planning complet avec date, début et fin de chaque séance.

---

## 🚀 Installation

Suivez ces étapes pour lancer le projet localement.

### Prérequis
*   **Java 21** (JDK)

### Lancement
1. Lancez l'application Spring Boot (classe `CinemaaApplication`).
2. Ouvrez **http://localhost:8080** dans votre navigateur.

> 💡 Au démarrage, la base est automatiquement remplie avec **5 films**, **3 salles** et **6 séances** de démonstration. Les données sont réinitialisées à chaque redémarrage.

---

## 🔌 API REST

L'interface s'appuie sur une API REST accessible sur `http://localhost:8080/api` :

| Ressource | Endpoints |
|---|---|
| **Films** | `GET` `POST` `/api/films` · `GET` `PUT` `DELETE` `/api/films/{id}` · `GET /api/films/recherche?titre=` |
| **Salles** | `GET` `POST` `/api/salles` · `GET` `PUT` `DELETE` `/api/salles/{id}` · `GET /api/salles/recherche/nom?nom=` · `GET /api/salles/recherche/equipement?equipement=` |
| **Séances** | `GET` `POST` `/api/seances` · `GET` `PUT` `DELETE` `/api/seances/{id}` · `GET /api/seances?salleId=&filmId=` |

---

## 👥 Auteurs
*   Kevin MADIVANANE
*   Abdel-Karim DOUZI
