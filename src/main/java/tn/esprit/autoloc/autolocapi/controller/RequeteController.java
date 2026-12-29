package tn.esprit.autoloc.autolocapi.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.PageRequest;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.autolocapi.domain.*;
import tn.esprit.autoloc.autolocapi.dto.*;
import tn.esprit.autoloc.autolocapi.repository.*;

import java.time.LocalDate;
import java.math.BigDecimal;
import java.util.List;

@RestController
@RequestMapping
@RequiredArgsConstructor
public class RequeteController {

    private final ContratRepo contratRepo;
    private final ReservationRepo reservationRepo;
    private final VehiculeRepo vehiculeRepo;
    private final ClientRepo clientRepo;
    private final AgenceRepo agenceRepo;

    // Keyword 1 : contrats d'un client par nom et prénom
    @GetMapping("/contrats/client")
    public List<Contrat> contratsClient(@RequestParam String nom,
                                        @RequestParam String prenom) {
        return contratRepo.findByClientNomAndClientPrenom(nom, prenom);
    }

    // Keyword 2 : réservations filtrées par client, véhicule et intervalle de dateFin
    @GetMapping("/reservations/recherche")
    public List<Reservation> reservations(
            @RequestParam Long idClient,
            @RequestParam Long idVehicule,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate debut,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate fin) {
        return reservationRepo
                .findByClient_IdClientAndVehicule_IdVehiculeAndDateFinBetweenOrderByDateFinDesc(
                        idClient, idVehicule, debut, fin);
    }

    // JPQL 1 : véhicules disponibles selon ville, catégorie et dates
    @GetMapping("/vehicules/disponibles")
    public List<Vehicule> disponibles(
            @RequestParam String ville,
            @RequestParam CategorieVehicule categorie,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate debut,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate fin) {
        return vehiculeRepo.findDisponibles(ville, categorie, debut, fin);
    }

    // JPQL 2 : chiffre d'affaires par agence
    @GetMapping("/agences/chiffre-affaires")
    public List<CaAgenceDto> chiffreAffaires() {
        return contratRepo.chiffreAffairesParAgence();
    }

    // Keyword 3 : agences ayant un contrat au-dessus du montant fourni.
    @GetMapping("/agences/contrats/montant-superieur")
    public List<Agence> agencesAvecContratSuperieur(@RequestParam BigDecimal montant) {
        return agenceRepo.findDistinctByContrats_MontantTotalGreaterThan(montant);
    }

    // JPQL 4 : top 5 clients
    @GetMapping("/clients/top")
    public List<TopClientDto> topClients() {
        return clientRepo.topClients(PageRequest.of(0, 5));
    }
}
