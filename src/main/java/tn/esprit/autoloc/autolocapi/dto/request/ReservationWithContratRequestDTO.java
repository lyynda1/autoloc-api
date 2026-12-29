package tn.esprit.autoloc.autolocapi.dto.request;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.math.BigDecimal;
import java.time.LocalDate;

public record ReservationWithContratRequestDTO(
        @NotNull Long clientId,
        @NotNull Long vehiculeId,
        @NotNull LocalDate dateDebut,
        @NotNull LocalDate dateFin,
        @NotNull LocalDate dateSignature,
        @Positive BigDecimal montantTotal,
        Long employeId
) {}
