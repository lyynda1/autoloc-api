package tn.esprit.autoloc.autolocapi.web.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.format.annotation.DateTimeFormat;
import tn.esprit.autoloc.autolocapi.dto.request.ContratRequestDTO;
import tn.esprit.autoloc.autolocapi.dto.response.ContratDTO;
import tn.esprit.autoloc.autolocapi.dto.response.ContratResponseDTO;
import tn.esprit.autoloc.autolocapi.service.IContratService;

import java.util.List;
import java.time.LocalDate;

@RestController
@RequestMapping("/contrats")
@RequiredArgsConstructor
@Tag(name = "Contrats", description = "Gestion des contrats de location")
public class ContratController {

    private final IContratService contratService;

    @GetMapping
    @Operation(summary = "Lister tous les contrats")
    @ApiResponse(responseCode = "200", description = "Liste récupérée avec succès")
    public List<ContratResponseDTO> findAll() {
        return contratService.getAllContrats();
    }

    @GetMapping("/{id}")
    @Operation(summary = "Consulter un contrat par son identifiant")
    @ApiResponse(responseCode = "200", description = "Contrat trouvé")
    @ApiResponse(responseCode = "404", description = "Contrat introuvable")
    public ContratResponseDTO findById(@Parameter(description = "Identifiant du contrat") @PathVariable Long id) {
        return contratService.getContratById(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary = "Créer un nouveau contrat")
    @ApiResponse(responseCode = "201", description = "Contrat créé avec succès")
    @ApiResponse(responseCode = "400", description = "Données invalides")
    public ContratResponseDTO create(@Valid @RequestBody ContratRequestDTO dto) {
        return contratService.createContrat(dto);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Modifier un contrat existant")
    @ApiResponse(responseCode = "200", description = "Contrat modifié avec succès")
    @ApiResponse(responseCode = "404", description = "Contrat introuvable")
    @ApiResponse(responseCode = "400", description = "Données invalides")
    public ContratResponseDTO update(@PathVariable Long id, @Valid @RequestBody ContratRequestDTO dto) {
        return contratService.updateContrat(id, dto);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @Operation(summary = "Supprimer un contrat")
    @ApiResponse(responseCode = "204", description = "Contrat supprimé avec succès")
    @ApiResponse(responseCode = "404", description = "Contrat introuvable")
    public void deleteById(@PathVariable Long id) {
        contratService.deleteContrat(id);
    }

    @PostMapping("/affecter-reservation")
    @Operation(summary = "Créer et affecter un contrat à la réservation correspondant aux dates")
    public ContratDTO affecterAReservation(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate dateSignature,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate dateDebut,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate dateFin) {
        return contratService.affecterContratAReservation(dateSignature, dateDebut, dateFin);
    }
}
