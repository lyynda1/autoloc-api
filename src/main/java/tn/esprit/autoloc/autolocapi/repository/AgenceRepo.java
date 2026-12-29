package tn.esprit.autoloc.autolocapi.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.esprit.autoloc.autolocapi.domain.Agence;

import java.math.BigDecimal;
import java.util.List;

public interface AgenceRepo extends JpaRepository<Agence, Long> {

    // Keyword 3 : agences ayant un contrat dont le montant total dépasse le seuil
    List<Agence> findDistinctByContrats_MontantTotalGreaterThan(BigDecimal montant);
}
