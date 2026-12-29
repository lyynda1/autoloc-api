package tn.esprit.autoloc.autolocapi.web.controller;

import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import tn.esprit.autoloc.autolocapi.domain.Maintenance;
import tn.esprit.autoloc.autolocapi.repository.IMaintenanceRepository;

@RestController
@RequestMapping("/maintenances")
@Tag(name = "Maintenances", description = "Gestion CRUD des maintenances")
public class MaintenanceController extends AbstractCrudController<Maintenance> {
    public MaintenanceController(IMaintenanceRepository repository) {
        super(repository, Maintenance::setIdMaintenance);
    }
}
