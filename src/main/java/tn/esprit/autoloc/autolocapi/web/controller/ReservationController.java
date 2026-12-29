package tn.esprit.autoloc.autolocapi.web.controller;

import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import tn.esprit.autoloc.autolocapi.domain.Reservation;
import tn.esprit.autoloc.autolocapi.repository.IReservationRepository;

@RestController
@RequestMapping("/reservations")
@Tag(name = "Réservations", description = "Gestion CRUD des réservations")
public class ReservationController extends AbstractCrudController<Reservation> {
    public ReservationController(IReservationRepository repository) {
        super(repository, Reservation::setIdReservation);
    }
}
