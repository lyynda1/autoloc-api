package tn.esprit.autoloc.autolocapi.web.controller;

import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import tn.esprit.autoloc.autolocapi.domain.Equipement;
import tn.esprit.autoloc.autolocapi.repository.IEquipementRepository;

@RestController
@RequestMapping("/equipements")
@Tag(name = "Équipements", description = "Gestion CRUD des équipements")
public class EquipementController extends AbstractCrudController<Equipement> {
    public EquipementController(IEquipementRepository repository) {
        super(repository, Equipement::setIdEquipement);
    }
}
