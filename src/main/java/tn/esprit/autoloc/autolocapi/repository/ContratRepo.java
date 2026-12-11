package tn.esprit.autoloc.autolocapi.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import tn.esprit.autoloc.autolocapi.domain.Contrat;
import tn.esprit.autoloc.autolocapi.dto.CaAgenceDto;

import java.util.List;

public interface ContratRepo extends JpaRepository<Contrat, Long> {

    @Query("""
        SELECT c FROM Contrat c
        WHERE c.reservation.client.nom = :nom
          AND c.reservation.client.prenom = :prenom
        """)
    List<Contrat> findByClientNomAndClientPrenom(@Param("nom") String nom,
                                                 @Param("prenom") String prenom);

    @Query("""
        SELECT a.idAgence AS idAgence,
               a.nom AS nom,
               CAST(COALESCE(SUM(c.montantTotal), 0) AS double) AS chiffreAffaires
        FROM Contrat c JOIN c.agence a
        GROUP BY a.idAgence, a.nom
        """)
    List<CaAgenceDto> chiffreAffairesParAgence();
}