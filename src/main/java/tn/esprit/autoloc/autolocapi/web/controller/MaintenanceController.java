package tn.esprit.autoloc.autolocapi.web.controller;

import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Operation;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import tn.esprit.autoloc.autolocapi.domain.Maintenance;
import tn.esprit.autoloc.autolocapi.dto.response.VehiculeDTO;
import tn.esprit.autoloc.autolocapi.repository.IMaintenanceRepository;
import tn.esprit.autoloc.autolocapi.service.IMaintenanceService;

@RestController
@RequestMapping("/maintenances")
@Tag(name = "Maintenances", description = "Gestion CRUD des maintenances")
public class MaintenanceController extends AbstractCrudController<Maintenance> {
    private final IMaintenanceService maintenanceService;

    public MaintenanceController(IMaintenanceRepository repository, IMaintenanceService maintenanceService) {
        super(repository, Maintenance::setIdMaintenance);
        this.maintenanceService = maintenanceService;
    }

    @PostMapping("/affecter-vehicule")
    @Operation(summary = "Affecter une maintenance au véhicule immatriculé")
    public VehiculeDTO affecterAuVehicule(@RequestParam String description, @RequestParam String immatriculation) {
        return maintenanceService.affecterMaintenanceAvehicule(description, immatriculation);
    }
}
