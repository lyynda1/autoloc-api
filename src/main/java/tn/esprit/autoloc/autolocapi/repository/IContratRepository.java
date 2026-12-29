package tn.esprit.autoloc.autolocapi.repository;

import tn.esprit.autoloc.autolocapi.domain.Contrat;
import tn.esprit.autoloc.autolocapi.domain.StatutReservation;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface IContratRepository extends JpaRepository<Contrat, Long> {

    Optional<Contrat> findByReservation_IdReservation(Long idReservation);

    @Query("""
            SELECT c FROM Contrat c
            WHERE c.valide = true
              AND c.reservation.statut = :statut
              AND c.reservation.dateFin BETWEEN :debut AND :fin
            ORDER BY c.reservation.dateFin
            """)
    List<Contrat> findContratsArrivantAEcheance(@Param("statut") StatutReservation statut,
                                                @Param("debut") LocalDate debut,
                                                @Param("fin") LocalDate fin);
}
