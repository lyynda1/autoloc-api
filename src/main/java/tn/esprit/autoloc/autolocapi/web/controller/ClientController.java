package tn.esprit.autoloc.autolocapi.web.controller;

import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import tn.esprit.autoloc.autolocapi.domain.Client;
import tn.esprit.autoloc.autolocapi.repository.IClientRepository;

@RestController
@RequestMapping("/clients")
@Tag(name = "Clients", description = "Gestion CRUD des clients")
public class ClientController extends AbstractCrudController<Client> {
    public ClientController(IClientRepository repository) {
        super(repository, Client::setIdClient);
    }
}
