package tn.esprit.autoloc.autolocapi.web.controller;

import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import tn.esprit.autoloc.autolocapi.domain.Vehicule;
import tn.esprit.autoloc.autolocapi.repository.IVehiculeRepository;

@RestController
@RequestMapping("/vehicules")
@Tag(name = "Véhicules", description = "Gestion CRUD des véhicules")
public class VehiculeController extends AbstractCrudController<Vehicule> {
    public VehiculeController(IVehiculeRepository repository) {
        super(repository, Vehicule::setIdVehicule);
    }
}
