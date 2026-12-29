package tn.esprit.autoloc.autolocapi.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import tn.esprit.autoloc.autolocapi.domain.Vehicule;
import tn.esprit.autoloc.autolocapi.domain.CategorieVehicule;

import java.time.LocalDate;
import java.util.List;

public interface VehiculeRepo extends JpaRepository<Vehicule, Long> {

    // JPQL 1 : véhicules disponibles (aucune réservation chevauchante)
    @Query("""
        SELECT v FROM Vehicule v
        WHERE v.agence.ville = :ville
          AND v.categorie = :categorie
          AND NOT EXISTS (
              SELECT r FROM Reservation r
              WHERE r.vehicule = v
                AND r.dateDebut < :fin
                AND r.dateFin > :debut)
        """)
    List<Vehicule> findDisponibles(@Param("ville") String ville,
                                   @Param("categorie") CategorieVehicule categorie,
                                   @Param("debut") LocalDate debut,
                                   @Param("fin") LocalDate fin);
}
