package tn.esprit.autoloc.autolocapi.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tn.esprit.autoloc.autolocapi.domain.Contrat;
import tn.esprit.autoloc.autolocapi.domain.Employe;
import tn.esprit.autoloc.autolocapi.domain.Reservation;
import tn.esprit.autoloc.autolocapi.dto.request.ContratRequestDTO;
import tn.esprit.autoloc.autolocapi.dto.response.ContratResponseDTO;
import tn.esprit.autoloc.autolocapi.exception.ResourceNotFoundException;
import tn.esprit.autoloc.autolocapi.mapper.ContratMapper;
import tn.esprit.autoloc.autolocapi.repository.IContratRepository;
import tn.esprit.autoloc.autolocapi.repository.IEmployeRepository;
import tn.esprit.autoloc.autolocapi.repository.IReservationRepository;
import tn.esprit.autoloc.autolocapi.service.IContratService;

import java.util.List;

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