package tn.esprit.autoloc.autolocapi.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import tn.esprit.autoloc.autolocapi.domain.Agence;

import java.math.BigDecimal;
import java.util.List;

public interface AgenceRepo extends JpaRepository<Agence, Long> {

    // Keyword 3 : agences ayant un contrat dont le montant total dépasse le seuil
    @Query("select distinct a from Agence a join a.contrats c where c.montantTotal > :montant")
    List<Agence> findAvecContratSuperieurA(@Param("montant") BigDecimal montant);
}
