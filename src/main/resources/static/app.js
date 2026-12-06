const API_FILMS = "/api/films";
const API_SALLES = "/api/salles";
const API_SEANCES = "/api/seances";

document.addEventListener("DOMContentLoaded", () => {
    chargerStatistiques();
    chargerSeancesDuJour();
    chargerFilms();
    chargerSalles();
    chargerSeances();
    chargerListesDeroulantes();
    document.getElementById("filmForm").addEventListener("submit", enregistrerFilm);
    document.getElementById("salleForm").addEventListener("submit", enregistrerSalle);
    document.getElementById("seanceForm").addEventListener("submit", enregistrerSeance);
});


function afficherPage(nom) {
    document.querySelectorAll(".page").forEach(p => p.classList.remove("active"));
    document.querySelectorAll(".nav-link").forEach(b => {
        b.classList.toggle("active", b.dataset.page === nom);
    });
    document.getElementById("page-" + nom).classList.add("active");
    document.getElementById("pageTitle").textContent =
        document.querySelector('.nav-link[data-page="' + nom + '"]').textContent;
    document.getElementById("sidebar").classList.remove("open");
}

function ouvrirModal(id) {
    document.getElementById(id).showModal();
}

function fermerModal(id) {
    document.getElementById(id).close();
}

function afficherToast(message, erreur = false) {
    const toast = document.getElementById("toast");
    toast.textContent = message;
    toast.className = "toast show" + (erreur ? " error" : "");
    setTimeout(() => toast.classList.remove("show"), 3500);
}

async function chargerStatistiques() {
    const responseFilms = await fetch(API_FILMS);
    const films = await responseFilms.json();

    const responseSalles = await fetch(API_SALLES);
    const salles = await responseSalles.json();

    const responseSeances = await fetch(API_SEANCES);
    const seances = await responseSeances.json();

    document.getElementById("statFilms").textContent = films.length;
    document.getElementById("statSalles").textContent = salles.length;
    document.getElementById("statSeances").textContent = seances.length;
}

async function chargerSeancesDuJour() {
    const response = await fetch(API_SEANCES);
    const seances = await response.json();
    const now = new Date();

    let mois = now.getMonth() + 1;
    let jour = now.getDate();
    if (mois < 10) {
        mois = "0" + mois;
    }
    if (jour < 10) {
        jour = "0" + jour;
    }
    const aujourdhui = now.getFullYear() + "-" + mois + "-" + jour;

    const tbody = document.getElementById("seancesJourBody");
    tbody.innerHTML = "";

    let nombre = 0;
    seances.forEach(seance => {
        const date = seance.dateHeureDebut.substring(0, 10);
        if (date === aujourdhui) {
            const heureDebut = seance.dateHeureDebut.substring(11, 16);
            const heureFin = seance.dateHeureFin.substring(11, 16);
            const tr = document.createElement("tr");
            tr.innerHTML = `
                <td><strong>${seance.filmTitre}</strong></td>
                <td>${seance.salleNom}</td>
                <td>${heureDebut}</td>
                <td>${heureFin}</td>
                <td>${seance.tarif.toFixed(2)} €</td>
            `;
            tbody.appendChild(tr);
            nombre++;
        }
    });

    if (nombre === 0) {
        tbody.innerHTML = "<tr><td colspan=\"5\" class=\"empty\">Aucune séance aujourd'hui.</td></tr>";
    }
}

async function chargerFilms() {
    document.getElementById("filmSearch").value = "";
    const response = await fetch(API_FILMS);
    const films = await response.json();
    afficherTableauFilms(films);
}

async function rechercherFilms() {
    const motCle = document.getElementById("filmSearch").value.trim();
    if (!motCle) {
        chargerFilms();
        return;
    }
    const response = await fetch(API_FILMS + "/recherche?titre=" + encodeURIComponent(motCle));
    const films = await response.json();
    afficherTableauFilms(films);
}

function afficherTableauFilms(films) {
    const tbody = document.getElementById("filmsBody");
    tbody.innerHTML = "";
    if (films.length === 0) {
        tbody.innerHTML = "<tr><td colspan=\"8\" class=\"empty\">Aucun film trouvé.</td></tr>";
        return;
    }
    films.forEach(film => {
        const tr = document.createElement("tr");
        tr.innerHTML = `
            <td>${film.id}</td>
            <td>${film.titre}</td>
            <td>${film.realisateur}</td>
            <td>${film.duree} min</td>
            <td>${film.genre}</td>
            <td>${film.dateSortie || ""}</td>
            <td>${film.synopsis || ""}</td>
            <td>
                <div class="actions">
                    <button class="btn-sm" onclick="ouvrirFormFilm(${film.id})">Modifier</button>
                    <button class="btn-sm delete" onclick="supprimerFilm(${film.id})">Supprimer</button>
                </div>
            </td>
        `;
        tbody.appendChild(tr);
    });
}

async function ouvrirFormFilm(id) {
    const response = await fetch(API_FILMS + "/" + id);
    const film = await response.json();

    document.getElementById("filmId").value = film.id;
    document.getElementById("filmTitre").value = film.titre;
    document.getElementById("filmRealisateur").value = film.realisateur;
    document.getElementById("filmDuree").value = film.duree;
    document.getElementById("filmDateSortie").value = film.dateSortie || "";
    document.getElementById("filmGenre").value = film.genre;
    document.getElementById("filmSynopsis").value = film.synopsis || "";

    document.getElementById("filmFormTitre").textContent = "Modifier un film";
    document.getElementById("filmSubmitBtn").textContent = "Enregistrer les modifications";
    document.getElementById("filmCancelBtn").style.display = "inline-block";
    document.getElementById("filmError").style.display = "none";
    document.getElementById("filmSuccess").style.display = "none";
    window.scrollTo({ top: 0, behavior: "smooth" });
}

function annulerModificationFilm() {
    document.getElementById("filmForm").reset();
    document.getElementById("filmId").value = "";
    document.getElementById("filmFormTitre").textContent = "Ajouter un film";
    document.getElementById("filmSubmitBtn").textContent = "Ajouter le film";
    document.getElementById("filmCancelBtn").style.display = "none";
    document.getElementById("filmError").style.display = "none";
    document.getElementById("filmSuccess").style.display = "none";
}

async function enregistrerFilm(event) {
    event.preventDefault();

    const errorBox = document.getElementById("filmError");
    const successBox = document.getElementById("filmSuccess");
    errorBox.style.display = "none";
    successBox.style.display = "none";

    const filmId = document.getElementById("filmId").value;

    const payload = {
        titre: document.getElementById("filmTitre").value,
        realisateur: document.getElementById("filmRealisateur").value,
        duree: document.getElementById("filmDuree").value ? Number(document.getElementById("filmDuree").value) : null,
        genre: document.getElementById("filmGenre").value,
        dateSortie: document.getElementById("filmDateSortie").value || null,
        synopsis: document.getElementById("filmSynopsis").value
    };

    let response;
    if (filmId) {
        response = await fetch(API_FILMS + "/" + filmId, {
            method: "PUT",
            headers: { "Content-Type": "application/json" },
            body: JSON.stringify(payload)
        });
    } else {
        response = await fetch(API_FILMS, {
            method: "POST",
            headers: { "Content-Type": "application/json" },
            body: JSON.stringify(payload)
        });
    }

    if (response.ok) {
        const message = filmId ? "Film modifié avec succès !" : "Film ajouté avec succès !";
        document.getElementById("filmForm").reset();
        document.getElementById("filmId").value = "";
        document.getElementById("filmFormTitre").textContent = "Ajouter un film";
        document.getElementById("filmSubmitBtn").textContent = "Ajouter le film";
        document.getElementById("filmCancelBtn").style.display = "none";
        successBox.textContent = message;
        successBox.style.display = "block";
        chargerFilms();
    } else {
        const erreurs = await response.json();
        let messages = "<strong>Erreur de validation (HTTP " + response.status + ") :</strong><br>";
        for (const champ in erreurs) {
            messages = messages + "- " + champ + " : " + erreurs[champ] + "<br>";
        }
        errorBox.innerHTML = messages;
        errorBox.style.display = "block";
    }
}

async function supprimerFilm(id) {
    if (!confirm("Voulez-vous vraiment supprimer le film #" + id + " ?")) {
        return;
    }
    const response = await fetch(API_FILMS + "/" + id, { method: "DELETE" });
    if (response.ok) {
        chargerFilms();
    }
}

async function chargerSalles() {
    const response = await fetch(API_SALLES);
    const salles = await response.json();
    const container = document.getElementById("sallesGrid");
    container.innerHTML = "";
    if (salles.length === 0) {
        container.innerHTML = "<p class=\"empty\">Aucune salle enregistrée.</p>";
        return;
    }
    salles.forEach(salle => {
        const card = document.createElement("div");
        card.className = "room-card";
        card.innerHTML = `
            <h3>${salle.nom}</h3>
            <div class="capacity">${salle.capacite} <small>places</small></div>
            <p>${salle.equipement || ""}</p>
            <div class="actions">
                <button class="btn-sm" onclick="ouvrirFormSalle(${salle.id})">Modifier</button>
                <button class="btn-sm delete" onclick="supprimerSalle(${salle.id})">Supprimer</button>
            </div>
        `;
        container.appendChild(card);
    });
}

async function ouvrirFormSalle(id) {
    const response = await fetch(API_SALLES + "/" + id);
    const salle = await response.json();

    document.getElementById("salleId").value = salle.id;
    document.getElementById("salleNom").value = salle.nom;
    document.getElementById("salleCapacite").value = salle.capacite;
    document.getElementById("salleEquipement").value = salle.equipement || "";

    document.getElementById("salleFormTitre").textContent = "Modifier une salle";
    document.getElementById("salleSubmitBtn").textContent = "Enregistrer les modifications";
    document.getElementById("salleCancelBtn").style.display = "inline-block";
    document.getElementById("salleError").style.display = "none";
    document.getElementById("salleSuccess").style.display = "none";
    window.scrollTo({ top: 0, behavior: "smooth" });
}

function annulerModificationSalle() {
    document.getElementById("salleForm").reset();
    document.getElementById("salleId").value = "";
    document.getElementById("salleFormTitre").textContent = "Ajouter une salle";
    document.getElementById("salleSubmitBtn").textContent = "Ajouter la salle";
    document.getElementById("salleCancelBtn").style.display = "none";
    document.getElementById("salleError").style.display = "none";
    document.getElementById("salleSuccess").style.display = "none";
}

async function enregistrerSalle(event) {
    event.preventDefault();
    const errorBox = document.getElementById("salleError");
    const successBox = document.getElementById("salleSuccess");
    errorBox.style.display = "none";
    successBox.style.display = "none";
    const salleId = document.getElementById("salleId").value;
    const payload = {
        nom: document.getElementById("salleNom").value,
        capacite: document.getElementById("salleCapacite").value ? Number(document.getElementById("salleCapacite").value) : null,
        equipement: document.getElementById("salleEquipement").value
    };
    let response;
    if (salleId) {
        response = await fetch(API_SALLES + "/" + salleId, {
            method: "PUT",
            headers: { "Content-Type": "application/json" },
            body: JSON.stringify(payload)
        });
    } else {
        response = await fetch(API_SALLES, {
            method: "POST",
            headers: { "Content-Type": "application/json" },
            body: JSON.stringify(payload)
        });
    }
    if (response.ok) {
        const message = salleId ? "Salle modifiée avec succès !" : "Salle ajoutée avec succès !";
        document.getElementById("salleForm").reset();
        document.getElementById("salleId").value = "";
        document.getElementById("salleFormTitre").textContent = "Ajouter une salle";
        document.getElementById("salleSubmitBtn").textContent = "Ajouter la salle";
        document.getElementById("salleCancelBtn").style.display = "none";
        successBox.textContent = message;
        successBox.style.display = "block";
        chargerSalles();
    } else {
        const erreurs = await response.json();
        let messages = "<strong>Erreur de validation (HTTP " + response.status + ") :</strong><br>";
        for (const champ in erreurs) {
            messages = messages + "- " + champ + " : " + erreurs[champ] + "<br>";
        }
        errorBox.innerHTML = messages;
        errorBox.style.display = "block";
    }
}

async function supprimerSalle(id) {
    if (!confirm("Voulez-vous vraiment supprimer la salle #" + id + " ?")) {
        return;
    }
    const response = await fetch(API_SALLES + "/" + id, { method: "DELETE" });
    if (response.ok) {
        chargerSalles();
    }
}

async function chargerListesDeroulantes() {
    const responseFilms = await fetch(API_FILMS);
    const films = await responseFilms.json();
    const responseSalles = await fetch(API_SALLES);
    const salles = await responseSalles.json();
    const seanceFilm = document.getElementById("seanceFilm");
    const filtreFilm = document.getElementById("filtreFilm");
    const seanceSalle = document.getElementById("seanceSalle");
    const filtreSalle = document.getElementById("filtreSalle");

    seanceFilm.innerHTML = "<option value=\"\">-- Sélectionnez un film --</option>";
    filtreFilm.innerHTML = "<option value=\"\">Tous les films</option>";
    seanceSalle.innerHTML = "<option value=\"\">-- Sélectionnez une salle --</option>";
    filtreSalle.innerHTML = "<option value=\"\">Toutes les salles</option>";

    films.forEach(film => {
        const option1 = document.createElement("option");
        option1.value = film.id;
        option1.textContent = film.titre;
        seanceFilm.appendChild(option1);

        const option2 = document.createElement("option");
        option2.value = film.id;
        option2.textContent = film.titre;
        filtreFilm.appendChild(option2);
    });

    salles.forEach(salle => {
        const option1 = document.createElement("option");
        option1.value = salle.id;
        option1.textContent = salle.nom;
        seanceSalle.appendChild(option1);

        const option2 = document.createElement("option");
        option2.value = salle.id;
        option2.textContent = salle.nom;
        filtreSalle.appendChild(option2);
    });
}

async function chargerSeances() {
    document.getElementById("filtreSalle").value = "";
    document.getElementById("filtreFilm").value = "";

    const response = await fetch(API_SEANCES);
    const seances = await response.json();

    afficherTableauSeances(seances);
}

async function filtrerSeances() {
    const salleId = document.getElementById("filtreSalle").value;
    const filmId = document.getElementById("filtreFilm").value;

    let url = API_SEANCES;
    if (salleId && filmId) {
        url = API_SEANCES + "?salleId=" + salleId + "&filmId=" + filmId;
    } else if (salleId) {
        url = API_SEANCES + "?salleId=" + salleId;
    } else if (filmId) {
        url = API_SEANCES + "?filmId=" + filmId;
    }

    const response = await fetch(url);
    const seances = await response.json();
    afficherTableauSeances(seances);
}

function afficherTableauSeances(seances) {
    const tbody = document.getElementById("seancesBody");
    tbody.innerHTML = "";
    if (seances.length === 0) {
        tbody.innerHTML = "<tr><td colspan=\"8\" class=\"empty\">Aucune séance trouvée.</td></tr>";
        return;
    }
    seances.forEach(seance => {
        const date = seance.dateHeureDebut.substring(0, 10);
        const heureDebut = seance.dateHeureDebut.substring(11, 16);
        const heureFin = seance.dateHeureFin.substring(11, 16);
        const tr = document.createElement("tr");
        tr.innerHTML = `
            <td>${seance.id}</td>
            <td><strong>${seance.filmTitre}</strong></td>
            <td>${seance.salleNom}</td>
            <td>${date}</td>
            <td>${heureDebut}</td>
            <td>${heureFin}</td>
            <td>${seance.tarif.toFixed(2)} €</td>
            <td>
                <div class="actions">
                    <button class="btn-sm" onclick="ouvrirFormSeance(${seance.id})">Modifier</button>
                    <button class="btn-sm delete" onclick="supprimerSeance(${seance.id})">Annuler</button>
                </div>
            </td>
        `;
        tbody.appendChild(tr);
    });
}

async function ouvrirFormSeance(id) {
    await chargerListesDeroulantes();

    document.getElementById("seanceError").style.display = "none";
    document.getElementById("seanceSuccess").style.display = "none";

    const response = await fetch(API_SEANCES + "/" + id);
    const seance = await response.json();

    document.getElementById("seanceId").value = seance.id;
    document.getElementById("seanceFilm").value = seance.filmId;
    document.getElementById("seanceSalle").value = seance.salleId;
    document.getElementById("seanceDate").value = seance.dateHeureDebut.substring(0, 10);
    document.getElementById("seanceHeure").value = seance.dateHeureDebut.substring(11, 16);
    document.getElementById("seanceTarif").value = seance.tarif;

    document.getElementById("seanceFormTitre").textContent = "Modifier la séance";
    document.getElementById("seanceSubmitBtn").textContent = "Enregistrer les modifications";
    document.getElementById("seanceCancelBtn").style.display = "inline-block";
    window.scrollTo({ top: 0, behavior: "smooth" });
}

async function annulerModificationSeance() {
    document.getElementById("seanceForm").reset();
    document.getElementById("seanceId").value = "";
    document.getElementById("seanceFormTitre").textContent = "Programmer une séance";
    document.getElementById("seanceSubmitBtn").textContent = "Enregistrer la séance";
    document.getElementById("seanceCancelBtn").style.display = "none";
    document.getElementById("seanceError").style.display = "none";
    document.getElementById("seanceSuccess").style.display = "none";
    await chargerListesDeroulantes();
}

async function enregistrerSeance(event) {
    event.preventDefault();
    const errorBox = document.getElementById("seanceError");
    const successBox = document.getElementById("seanceSuccess");
    errorBox.style.display = "none";
    successBox.style.display = "none";

    const seanceId = document.getElementById("seanceId").value;
    const date = document.getElementById("seanceDate").value;
    const heure = document.getElementById("seanceHeure").value;

    const payload = {
        filmId: document.getElementById("seanceFilm").value ? Number(document.getElementById("seanceFilm").value) : null,
        salleId: document.getElementById("seanceSalle").value ? Number(document.getElementById("seanceSalle").value) : null,
        dateHeureDebut: date && heure ? date + "T" + heure : null,
        tarif: document.getElementById("seanceTarif").value ? Number(document.getElementById("seanceTarif").value) : null
    };

    let response;
    if (seanceId) {
        response = await fetch(API_SEANCES + "/" + seanceId, {
            method: "PUT",
            headers: { "Content-Type": "application/json" },
            body: JSON.stringify(payload)
        });
    } else {
        response = await fetch(API_SEANCES, {
            method: "POST",
            headers: { "Content-Type": "application/json" },
            body: JSON.stringify(payload)
        });
    }

    if (response.ok) {
        const message = seanceId ? "Séance modifiée avec succès !" : "Séance programmée avec succès !";
        await annulerModificationSeance();
        successBox.textContent = message;
        successBox.style.display = "block";
        chargerSeances();
        chargerStatistiques();
        chargerSeancesDuJour();
    } else {
        const erreurs = await response.json();
        let messages = "<strong>Erreur de validation (HTTP " + response.status + ") :</strong><br>";
        for (const champ in erreurs) {
            messages = messages + "- " + champ + " : " + erreurs[champ] + "<br>";
        }
        errorBox.innerHTML = messages;
        errorBox.style.display = "block";
    }
}

async function supprimerSeance(id) {
    if (!confirm("Voulez-vous vraiment annuler la séance #" + id + " ?")) {
        return;
    }
    const response = await fetch(API_SEANCES + "/" + id, { method: "DELETE" });
    if (response.ok) {
        afficherToast("Séance annulée.");
        chargerSeances();
        chargerStatistiques();
        chargerSeancesDuJour();
    }
}
