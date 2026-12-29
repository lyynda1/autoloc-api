package tn.esprit.autoloc.autolocapi.mapper;

import org.springframework.stereotype.Component;
import tn.esprit.autoloc.autolocapi.domain.Vehicule;
import tn.esprit.autoloc.autolocapi.dto.response.VehiculeDTO;

import java.util.List;

@Component
public class VehiculeMapper {
    public VehiculeDTO toDto(Vehicule vehicule) {
        List<Long> equipementIds = vehicule.getEquipements() == null ? List.of()
                : vehicule.getEquipements().stream().map(e -> e.getIdEquipement()).toList();
        return new VehiculeDTO(vehicule.getIdVehicule(), vehicule.getImmatriculation(), vehicule.getMarque(),
                vehicule.getModele(), vehicule.getCategorie(), vehicule.getTarifJournalier(),
                vehicule.getStatut(), vehicule.getAgence() == null ? null : vehicule.getAgence().getIdAgence(),
                equipementIds);
    }
}
