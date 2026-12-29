package tn.esprit.autoloc.autolocapi.web.controller;

import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Operation;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import tn.esprit.autoloc.autolocapi.domain.Reservation;
import tn.esprit.autoloc.autolocapi.dto.request.ReservationWithContratRequestDTO;
import tn.esprit.autoloc.autolocapi.dto.response.ReservationResponseDTO;
import tn.esprit.autoloc.autolocapi.repository.IReservationRepository;
import tn.esprit.autoloc.autolocapi.service.IReservationService;

@RestController
@RequestMapping("/reservations")
@Tag(name = "Réservations", description = "Gestion CRUD des réservations")
public class ReservationController extends AbstractCrudController<Reservation> {
    private final IReservationService reservationService;

    public ReservationController(IReservationRepository repository, IReservationService reservationService) {
        super(repository, Reservation::setIdReservation);
        this.reservationService = reservationService;
    }

    @PutMapping("/{idReservation}/client")
    @Operation(summary = "Affecter une réservation à un client par son nom et son prénom")
    public ReservationResponseDTO affecterAuClient(@PathVariable Long idReservation,
                                                   @RequestParam String nom,
                                                   @RequestParam String prenom) {
        return reservationService.affecterReservationAClient(idReservation, nom, prenom);
    }

    @PostMapping("/avec-contrat")
    @Operation(summary = "Créer une réservation et son contrat associé")
    public ReservationResponseDTO creerAvecContrat(@Valid @RequestBody ReservationWithContratRequestDTO requestDTO) {
        return reservationService.creerReservationEtContratAssocie(requestDTO);
    }
}
