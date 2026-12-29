package tn.esprit.autoloc.autolocapi.dto.response;

import tn.esprit.autoloc.autolocapi.domain.StatutReservation;

import java.time.LocalDate;

public record ReservationResponseDTO(
        Long idReservation,
        LocalDate dateDebut,
        LocalDate dateFin,
        StatutReservation statut,
        Long idClient,
        String nomClient,
        String prenomClient,
        Long idVehicule,
        Long idContrat
) {}
