package tn.esprit.autoloc.autolocapi.web.controller;

import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import tn.esprit.autoloc.autolocapi.domain.Employe;
import tn.esprit.autoloc.autolocapi.repository.IEmployeRepository;

@RestController
@RequestMapping("/employes")
@Tag(name = "Employés", description = "Gestion CRUD des employés")
public class EmployeController extends AbstractCrudController<Employe> {
    public EmployeController(IEmployeRepository repository) {
        super(repository, Employe::setIdEmploye);
    }
}
