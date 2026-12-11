package tn.esprit.autoloc.autolocapi.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.PageRequest;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.autolocapi.domain.*;
import tn.esprit.autoloc.autolocapi.dto.*;
import tn.esprit.autoloc.autolocapi.repository.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping
@RequiredArgsConstructor
public class RequeteController {

    private final ContratRepo contratRepo;
    private final ReservationRepo reservationRepo;
    private final VehiculeRepo vehiculeRepo;
    private final ClientRepo clientRepo;

    // Keyword 1 : contrats d'un client par nom et prénom
    @GetMapping("/contrats/client")
    public List<Contrat> contratsClient(@RequestParam String nom,
                                        @RequestParam String prenom) {
        return contratRepo.findByClientNomAndClientPrenom(nom, prenom);
    }

    // Keyword 2 : réservations filtrées par client, véhicule et intervalle de dateFin
    @GetMapping("/reservations")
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
            @RequestParam String categorie,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate debut,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate fin) {
        return vehiculeRepo.findDisponibles(ville, categorie, debut, fin);
    }

    // JPQL 2 : chiffre d'affaires par agence
    @GetMapping("/agences/chiffre-affaires")
    public List<CaAgenceDto> chiffreAffaires() {
        return contratRepo.chiffreAffairesParAgence();
    }

    // JPQL 4 : top 5 clients
    @GetMapping("/clients/top")
    public List<TopClientDto> topClients() {
        return clientRepo.topClients(PageRequest.of(0, 5));
    }
}