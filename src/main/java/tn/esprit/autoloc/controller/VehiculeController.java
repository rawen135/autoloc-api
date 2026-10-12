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
import tn.esprit.autoloc.domain.Vehicule;
import tn.esprit.autoloc.service.IVehiculeService;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/vehicules")
@Tag(name = "Véhicules", description = "Gestion CRUD des véhicules")
public class VehiculeController {
    private final IVehiculeService vehiculeService;

    @Operation(summary = "Créer un véhicule")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Véhicule créé"),
            @ApiResponse(responseCode = "400", description = "Requête ou JSON invalide"),
            @ApiResponse(responseCode = "500", description = "Erreur serveur ou contrainte de base")
    })
    @PostMapping("/addVehicule")
    public Vehicule addVehicule(@RequestBody Vehicule vehicule) {
        return vehiculeService.addVehicule(vehicule);
    }

    @Operation(summary = "Lister les véhicules")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Liste des véhicules"),
            @ApiResponse(responseCode = "500", description = "Erreur serveur")
    })
    @GetMapping("/getVehicules")
    public List<Vehicule> getAllVehicules() {
        return vehiculeService.retrieveAllVehicules();
    }

    @Operation(summary = "Récupérer un véhicule par identifiant")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Véhicule retourné, ou null si absent"),
            @ApiResponse(responseCode = "400", description = "Identifiant invalide"),
            @ApiResponse(responseCode = "500", description = "Erreur serveur")
    })
    @GetMapping("/getVehiculeId/{idv}")
    public Vehicule getVehiculeById(@PathVariable long idv) {
        return vehiculeService.retrieveVehicule(idv);
    }

    @Operation(summary = "Modifier un véhicule")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Véhicule modifié"),
            @ApiResponse(responseCode = "400", description = "Requête ou JSON invalide"),
            @ApiResponse(responseCode = "500", description = "Erreur serveur ou contrainte de base")
    })
    @PutMapping("/updateVehicule")
    public Vehicule updateVehicule(@RequestBody Vehicule vehicule) {
        return vehiculeService.updateVehicule(vehicule);
    }

    @Operation(summary = "Supprimer un véhicule")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Véhicule supprimé"),
            @ApiResponse(responseCode = "400", description = "Identifiant invalide"),
            @ApiResponse(responseCode = "500", description = "Erreur serveur ou véhicule référencé")
    })
    @DeleteMapping("/deleteVehicule/{idv}")
    public void deleteVehicule(@PathVariable long idv) {
        vehiculeService.removeVehicule(idv);
    }
}
