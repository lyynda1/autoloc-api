package tn.esprit.autoloc.autolocapi.dto.request;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.math.BigDecimal;
import java.time.LocalDate;

public record ContratRequestDTO(

        @NotNull(message = "La date de signature est obligatoire")
        LocalDate dateSignature,

        @NotNull(message = "Le montant total est obligatoire")
        @Positive(message = "Le montant doit être strictement positif")
        BigDecimal montantTotal,

        @NotNull(message = "Le champ valide est obligatoire")
        Boolean valide,

        @NotNull(message = "La réservation est obligatoire")
        Long reservationId,

        @NotNull(message = "L'employé est obligatoire")
        Long employeId
) {}