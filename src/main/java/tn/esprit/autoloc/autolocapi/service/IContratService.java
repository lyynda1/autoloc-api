package tn.esprit.autoloc.autolocapi.service;

import tn.esprit.autoloc.autolocapi.dto.request.ContratRequestDTO;
import tn.esprit.autoloc.autolocapi.dto.response.ContratResponseDTO;
import tn.esprit.autoloc.autolocapi.dto.response.ContratDTO;
import java.time.LocalDate;

import java.util.List;

public interface IContratService {
    List<ContratResponseDTO> getAllContrats();
    ContratResponseDTO getContratById(Long id);
    ContratResponseDTO createContrat(ContratRequestDTO dto);
    ContratResponseDTO updateContrat(Long id, ContratRequestDTO dto);
    void deleteContrat(Long id);
    ContratDTO affecterContratAReservation(LocalDate dateSignature, LocalDate dateDebut, LocalDate dateFin);
}
