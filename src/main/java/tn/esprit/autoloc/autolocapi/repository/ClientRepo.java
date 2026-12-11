package tn.esprit.autoloc.autolocapi.repository;

import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import tn.esprit.autoloc.autolocapi.domain.Client;
import tn.esprit.autoloc.autolocapi.dto.TopClientDto;

import java.util.List;

public interface ClientRepo extends JpaRepository<Client, Long> {

    // JPQL 4 : clients classés par nombre de réservations (on limite à 5 via Pageable)
    @Query("""
        SELECT c.idClient AS idClient, c.nom AS nom, c.prenom AS prenom, COUNT(r) AS nbReservations
        FROM Reservation r JOIN r.client c
        GROUP BY c.idClient, c.nom, c.prenom
        ORDER BY COUNT(r) DESC
        """)
    List<TopClientDto> topClients(Pageable pageable);
}