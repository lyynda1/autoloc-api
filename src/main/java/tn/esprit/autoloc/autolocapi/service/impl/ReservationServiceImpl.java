package tn.esprit.autoloc.autolocapi.service.impl;

import java.util.List;
import java.math.BigDecimal;
import java.time.temporal.ChronoUnit;
import org.springframework.transaction.annotation.Transactional;
import tn.esprit.autoloc.autolocapi.domain.Client;
import tn.esprit.autoloc.autolocapi.domain.Contrat;
import tn.esprit.autoloc.autolocapi.domain.Employe;
import tn.esprit.autoloc.autolocapi.domain.StatutReservation;
import tn.esprit.autoloc.autolocapi.domain.Vehicule;
import tn.esprit.autoloc.autolocapi.dto.request.ReservationWithContratRequestDTO;
import tn.esprit.autoloc.autolocapi.dto.response.ReservationResponseDTO;
import tn.esprit.autoloc.autolocapi.repository.IClientRepository;
import tn.esprit.autoloc.autolocapi.repository.IContratRepository;
import tn.esprit.autoloc.autolocapi.repository.IEmployeRepository;
import tn.esprit.autoloc.autolocapi.repository.IVehiculeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.autoloc.autolocapi.domain.Reservation;
import tn.esprit.autoloc.autolocapi.exception.ResourceNotFoundException;
import tn.esprit.autoloc.autolocapi.repository.IReservationRepository;
import tn.esprit.autoloc.autolocapi.service.IReservationService;

@Service
@RequiredArgsConstructor
@Transactional
public class ReservationServiceImpl implements IReservationService {

    private final IReservationRepository reservationRepository;
    private final IClientRepository clientRepository;
    private final IVehiculeRepository vehiculeRepository;
    private final IEmployeRepository employeRepository;
    private final IContratRepository contratRepository;

    @Override
    public Reservation create(Reservation reservation) {
        if (reservation.getIdReservation() != null) {
            throw new IllegalArgumentException("Une nouvelle réservation ne doit pas avoir d'identifiant");
        }
        if (reservation.getDateDebut() != null && reservation.getDateFin() != null
                && reservation.getDateFin().isBefore(reservation.getDateDebut())) {
            throw new IllegalArgumentException("La date de fin ne peut pas être antérieure à la date de début");
        }
        return reservationRepository.save(reservation);
    }

    @Override
    public Reservation findById(Long id) {
        return reservationRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Reservation", id));
    }

    @Override
    public List<Reservation> findAll() {
        return reservationRepository.findAll();
    }

    @Override
    public Reservation update(Long id, Reservation reservation) {
        Reservation existant = findById(id);
        if (reservation.getDateDebut() != null && reservation.getDateFin() != null
                && reservation.getDateFin().isBefore(reservation.getDateDebut())) {
            throw new IllegalArgumentException("La date de fin ne peut pas être antérieure à la date de début");
        }
        existant.setDateDebut(reservation.getDateDebut());
        existant.setDateFin(reservation.getDateFin());
        existant.setStatut(reservation.getStatut());
        existant.setClient(reservation.getClient());
        existant.setVehicule(reservation.getVehicule());
        return reservationRepository.save(existant);
    }

    @Override
    public void deleteById(Long id) {
        if (!reservationRepository.existsById(id)) {
            throw new ResourceNotFoundException("Reservation", id);
        }
        reservationRepository.deleteById(id);
    }

    @Override
    public ReservationResponseDTO affecterReservationAClient(Long idReservation, String nom, String prenom) {
        Reservation reservation = findById(idReservation);
        Client client = clientRepository.findFirstByNomAndPrenom(nom, prenom)
                .orElseThrow(() -> new ResourceNotFoundException("Client introuvable : " + nom + " " + prenom));
        reservation.setClient(client);
        return toResponse(reservationRepository.save(reservation),
                contratRepository.findByReservation_IdReservation(idReservation).orElse(null));
    }

    @Override
    public ReservationResponseDTO creerReservationEtContratAssocie(ReservationWithContratRequestDTO requestDTO) {
        if (!requestDTO.dateFin().isAfter(requestDTO.dateDebut())) {
            throw new IllegalArgumentException("La date de fin doit être postérieure à la date de début");
        }
        Client client = clientRepository.findById(requestDTO.clientId())
                .orElseThrow(() -> new ResourceNotFoundException("Client", requestDTO.clientId()));
        Vehicule vehicule = vehiculeRepository.findById(requestDTO.vehiculeId())
                .orElseThrow(() -> new ResourceNotFoundException("Vehicule", requestDTO.vehiculeId()));

        Reservation reservation = new Reservation();
        reservation.setClient(client);
        reservation.setVehicule(vehicule);
        reservation.setDateDebut(requestDTO.dateDebut());
        reservation.setDateFin(requestDTO.dateFin());
        reservation.setStatut(StatutReservation.CONFIRMEE);
        reservation = reservationRepository.save(reservation);

        Employe employe = requestDTO.employeId() == null ? null : employeRepository.findById(requestDTO.employeId())
                .orElseThrow(() -> new ResourceNotFoundException("Employe", requestDTO.employeId()));
        Contrat contrat = new Contrat();
        contrat.setDateSignature(requestDTO.dateSignature());
        contrat.setMontantTotal(requestDTO.montantTotal() == null
                ? calculateAmount(vehicule, requestDTO.dateDebut(), requestDTO.dateFin())
                : requestDTO.montantTotal());
        contrat.setValide(true);
        contrat.setReservation(reservation);
        contrat.setEmploye(employe);
        contrat.setAgence(employe != null && employe.getAgence() != null ? employe.getAgence() : vehicule.getAgence());
        contrat = contratRepository.save(contrat);
        return toResponse(reservation, contrat);
    }

    private BigDecimal calculateAmount(Vehicule vehicule, java.time.LocalDate debut, java.time.LocalDate fin) {
        long jours = ChronoUnit.DAYS.between(debut, fin);
        if (vehicule.getTarifJournalier() == null) {
            throw new IllegalArgumentException("Le véhicule doit avoir un tarif journalier pour calculer le contrat");
        }
        return vehicule.getTarifJournalier().multiply(BigDecimal.valueOf(jours));
    }

    private ReservationResponseDTO toResponse(Reservation reservation, Contrat contrat) {
        Client client = reservation.getClient();
        return new ReservationResponseDTO(reservation.getIdReservation(), reservation.getDateDebut(),
                reservation.getDateFin(), reservation.getStatut(), client == null ? null : client.getIdClient(),
                client == null ? null : client.getNom(), client == null ? null : client.getPrenom(),
                reservation.getVehicule() == null ? null : reservation.getVehicule().getIdVehicule(),
                contrat == null ? null : contrat.getIdContrat());
    }
}
