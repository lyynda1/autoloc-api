package tn.esprit.autoloc.autolocapi.web.controller;

import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import tn.esprit.autoloc.autolocapi.domain.Paiement;
import tn.esprit.autoloc.autolocapi.repository.IPaiementRepository;

@RestController
@RequestMapping("/paiements")
@Tag(name = "Paiements", description = "Gestion CRUD des paiements")
public class PaiementController extends AbstractCrudController<Paiement> {
    public PaiementController(IPaiementRepository repository) {
        super(repository, Paiement::setIdPaiement);
    }
}
