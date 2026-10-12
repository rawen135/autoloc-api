package tn.esprit.autoloc.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import tn.esprit.autoloc.domain.Agence;
import tn.esprit.autoloc.service.IagenceService;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/agences")
@Tag(name = "Agences", description = "Gestion CRUD des agences")
public class AgenceController {
    private final IagenceService agenceService;

    @Operation(summary = "Créer une agence")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Agence créée"),
            @ApiResponse(responseCode = "400", description = "Requête ou JSON invalide"),
            @ApiResponse(responseCode = "500", description = "Erreur serveur ou contrainte de base")
    })
    @PostMapping("/addAgence")
    public Agence addAgence(@RequestBody Agence agence) {
        return agenceService.addAgence(agence);
    }

    @Operation(summary = "Lister les agences")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Liste des agences"),
            @ApiResponse(responseCode = "500", description = "Erreur serveur")
    })
    @GetMapping("/getAgences")
    public List<Agence> getAllAgences() {
        return agenceService.retrieveAllAgences();
    }

    @Operation(summary = "Récupérer une agence par identifiant")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Agence retournée, ou null si absente"),
            @ApiResponse(responseCode = "400", description = "Identifiant invalide"),
            @ApiResponse(responseCode = "500", description = "Erreur serveur")
    })
    @GetMapping("/getAgenceId/{ida}")
    public Agence getAgenceById(@PathVariable long ida) {
        return agenceService.retrieveAgence(ida);
    }

    @Operation(summary = "Modifier une agence")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Agence modifiée"),
            @ApiResponse(responseCode = "400", description = "Requête ou JSON invalide"),
            @ApiResponse(responseCode = "500", description = "Erreur serveur ou contrainte de base")
    })
    @PutMapping("/updateAgence")
    public Agence updateAgence(@RequestBody Agence agence) {
        return agenceService.updateAgence(agence);
    }

    @Operation(summary = "Supprimer une agence")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Agence supprimée"),
            @ApiResponse(responseCode = "400", description = "Identifiant invalide"),
            @ApiResponse(responseCode = "500", description = "Erreur serveur ou agence référencée")
    })
    @DeleteMapping("/deleteAgence/{ida}")
    public void deleteAgence(@PathVariable long ida) {
        agenceService.removeAgence(ida);
    }
}
