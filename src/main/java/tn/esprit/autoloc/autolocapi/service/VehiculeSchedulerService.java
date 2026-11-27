package tn.esprit.autoloc.autolocapi.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tn.esprit.autoloc.autolocapi.domain.Contrat;
import tn.esprit.autoloc.autolocapi.domain.Reservation;
import tn.esprit.autoloc.autolocapi.domain.StatutReservation;
import tn.esprit.autoloc.autolocapi.domain.StatutVehicule;
import tn.esprit.autoloc.autolocapi.domain.Vehicule;
import tn.esprit.autoloc.autolocapi.repository.IContratRepository;
import tn.esprit.autoloc.autolocapi.repository.IReservationRepository;
import tn.esprit.autoloc.autolocapi.repository.IVehiculeRepository;

import java.time.LocalDate;
import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class VehiculeSchedulerService {

    private final IContratRepository contratRepository;
    private final IReservationRepository reservationRepository;
    private final IVehiculeRepository vehiculeRepository;

    /**
     * Du lundi au vendredi à 7h00 : contrats arrivant à échéance sous 48h.
     */
    @Scheduled(cron = "0 0 7 * * MON-FRI")
    @Transactional(readOnly = true)
    public void identifierContratsArrivantAEcheance() {
        LocalDate aujourdhui = LocalDate.now();
        LocalDate limite = aujourdhui.plusDays(2);

        List<Contrat> contrats = contratRepository
                .findContratsArrivantAEcheance(StatutReservation.CONFIRMEE, aujourdhui, limite);

        if (contrats.isEmpty()) {
            log.info("[Scheduler 7h] Aucun contrat n'arrive à échéance d'ici le {}.", limite);
        } else {
            log.info("[Scheduler 7h] {} contrat(s) arrivent à échéance d'ici le {} :", contrats.size(), limite);
            contrats.forEach(c -> log.info(" - Contrat #{} | réservation #{} | fin le {}",
                    c.getIdContrat(),
                    c.getReservation().getIdReservation(),
                    c.getReservation().getDateFin()));
        }
    }

    /**
     * Tous les jours à 1h00 : ferme les locations terminées (TERMINEE)
     * et remet le véhicule à DISPONIBLE.
     */
    @Scheduled(cron = "0 0 1 * * *")
    @Transactional
    public void cloturerLocationsTerminees() {
        List<Reservation> aCloturer = reservationRepository
                .findByStatutAndDateFinLessThanEqual(
                        StatutReservation.CONFIRMEE,
                        LocalDate.now()
                );
        int vehiculesLiberes = 0;
        for (Reservation reservation : aCloturer) {
            reservation.setStatut(StatutReservation.TERMINEE);

            Vehicule vehicule = reservation.getVehicule();
            if (vehicule != null && vehicule.getStatut() == StatutVehicule.LOUE) {
                vehicule.setStatut(StatutVehicule.DISPONIBLE);
                vehiculeRepository.save(vehicule);
                vehiculesLiberes++;
            }
        }
        reservationRepository.saveAll(aCloturer);

        log.info("[Scheduler 1h] {} location(s) clôturée(s) (TERMINEE), {} véhicule(s) remis à DISPONIBLE.",
                aCloturer.size(), vehiculesLiberes);
    }
}