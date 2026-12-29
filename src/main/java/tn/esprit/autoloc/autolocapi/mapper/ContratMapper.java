package tn.esprit.autoloc.autolocapi.mapper;

import org.springframework.stereotype.Component;
import tn.esprit.autoloc.autolocapi.domain.Contrat;
import tn.esprit.autoloc.autolocapi.domain.Employe;
import tn.esprit.autoloc.autolocapi.domain.Reservation;
import tn.esprit.autoloc.autolocapi.dto.request.ContratRequestDTO;
import tn.esprit.autoloc.autolocapi.dto.response.ContratResponseDTO;

@Component
public class ContratMapper {

    public Contrat toEntity(ContratRequestDTO dto, Reservation reservation, Employe employe) {
        Contrat contrat = new Contrat();
        updateEntity(contrat, dto, reservation, employe);
        return contrat;
    }

    public void updateEntity(Contrat contrat, ContratRequestDTO dto, Reservation reservation, Employe employe) {
        contrat.setDateSignature(dto.dateSignature());
        contrat.setMontantTotal(dto.montantTotal());
        contrat.setValide(dto.valide());
        contrat.setReservation(reservation);
        contrat.setEmploye(employe);
        contrat.setAgence(employe != null ? employe.getAgence()
                : reservation.getVehicule() != null ? reservation.getVehicule().getAgence() : null);
    }

    public ContratResponseDTO toResponse(Contrat contrat) {
        return new ContratResponseDTO(
                contrat.getIdContrat(),
                contrat.getDateSignature(),
                contrat.getMontantTotal(),
                contrat.isValide(),
                contrat.getReservation() != null ? contrat.getReservation().getIdReservation() : null,
                contrat.getEmploye() != null ? contrat.getEmploye().getIdEmploye() : null
        );
    }
}
