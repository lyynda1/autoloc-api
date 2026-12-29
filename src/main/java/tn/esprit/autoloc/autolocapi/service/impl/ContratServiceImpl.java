package tn.esprit.autoloc.autolocapi.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tn.esprit.autoloc.autolocapi.domain.Contrat;
import tn.esprit.autoloc.autolocapi.domain.Employe;
import tn.esprit.autoloc.autolocapi.domain.Reservation;
import tn.esprit.autoloc.autolocapi.dto.request.ContratRequestDTO;
import tn.esprit.autoloc.autolocapi.dto.response.ContratDTO;
import tn.esprit.autoloc.autolocapi.dto.response.ContratResponseDTO;
import tn.esprit.autoloc.autolocapi.exception.ResourceNotFoundException;
import tn.esprit.autoloc.autolocapi.mapper.ContratMapper;
import tn.esprit.autoloc.autolocapi.repository.IContratRepository;
import tn.esprit.autoloc.autolocapi.repository.IEmployeRepository;
import tn.esprit.autoloc.autolocapi.repository.IReservationRepository;
import tn.esprit.autoloc.autolocapi.service.IContratService;

import java.util.List;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

@Service
@RequiredArgsConstructor
@Transactional
public class ContratServiceImpl implements IContratService {

    private final IContratRepository contratRepository;
    private final IReservationRepository reservationRepository;
    private final IEmployeRepository employeRepository;
    private final ContratMapper contratMapper;

    @Override
    @Transactional(readOnly = true)
    public List<ContratResponseDTO> getAllContrats() {
        return contratRepository.findAll().stream()
                .map(contratMapper::toResponse)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public ContratResponseDTO getContratById(Long id) {
        return contratMapper.toResponse(findContrat(id));
    }

    @Override
    public ContratResponseDTO createContrat(ContratRequestDTO dto) {
        Reservation reservation = findReservation(dto.reservationId());
        Employe employe = findEmploye(dto.employeId());
        Contrat contrat = contratMapper.toEntity(dto, reservation, employe);
        return contratMapper.toResponse(contratRepository.save(contrat));
    }

    @Override
    public ContratResponseDTO updateContrat(Long id, ContratRequestDTO dto) {
        Contrat contrat = findContrat(id);
        Reservation reservation = findReservation(dto.reservationId());
        Employe employe = findEmploye(dto.employeId());
        contratMapper.updateEntity(contrat, dto, reservation, employe);
        return contratMapper.toResponse(contratRepository.save(contrat));
    }

    @Override
    public void deleteContrat(Long id) {
        contratRepository.delete(findContrat(id));
    }

    @Override
    public ContratDTO affecterContratAReservation(LocalDate dateSignature, LocalDate dateDebut, LocalDate dateFin) {
        if (dateSignature == null || dateDebut == null || dateFin == null || !dateFin.isAfter(dateDebut)) {
            throw new IllegalArgumentException("Les dates sont obligatoires et la date de fin doit suivre le début");
        }
        List<Reservation> candidates = reservationRepository.findByDateDebutAndDateFin(dateDebut, dateFin);
        if (candidates.isEmpty()) {
            throw new ResourceNotFoundException("Réservation introuvable pour la période demandée");
        }
        if (candidates.size() > 1) {
            throw new IllegalArgumentException("Plusieurs réservations ont ces dates ; la période doit être unique");
        }
        Reservation reservation = candidates.get(0);
        if (contratRepository.findByReservation_IdReservation(reservation.getIdReservation()).isPresent()) {
            throw new IllegalArgumentException("Cette réservation possède déjà un contrat");
        }
        if (reservation.getVehicule() == null || reservation.getVehicule().getTarifJournalier() == null) {
            throw new IllegalArgumentException("La réservation doit avoir un véhicule avec un tarif journalier");
        }

        long jours = ChronoUnit.DAYS.between(dateDebut, dateFin);
        BigDecimal montant = reservation.getVehicule().getTarifJournalier().multiply(BigDecimal.valueOf(jours));
        Contrat contrat = new Contrat();
        contrat.setDateSignature(dateSignature);
        contrat.setMontantTotal(montant);
        contrat.setValide(true);
        contrat.setReservation(reservation);
        contrat.setAgence(reservation.getVehicule().getAgence());
        contrat = contratRepository.save(contrat);
        return new ContratDTO(contrat.getIdContrat(), contrat.getDateSignature(), contrat.getMontantTotal(),
                contrat.isValide(), reservation.getIdReservation(), null,
                contrat.getAgence() == null ? null : contrat.getAgence().getIdAgence());
    }

    private Contrat findContrat(Long id) {
        return contratRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Contrat", id));
    }

    private Reservation findReservation(Long id) {
        return reservationRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Reservation", id));
    }

    private Employe findEmploye(Long id) {
        return employeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Employe", id));
    }
}
