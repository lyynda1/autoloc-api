package tn.esprit.autoloc.autolocapi.web.controller;

import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import tn.esprit.autoloc.autolocapi.domain.Agence;
import tn.esprit.autoloc.autolocapi.repository.IAgenceRepository;

@RestController
@RequestMapping("/agences")
@Tag(name = "Agences", description = "Gestion CRUD des agences")
public class AgenceController extends AbstractCrudController<Agence> {
    public AgenceController(IAgenceRepository repository) {
        super(repository, Agence::setIdAgence);
    }
}
