package tn.esprit.autoloc.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.domain.CategorieVehicule;
import tn.esprit.autoloc.domain.Vehicule;
import tn.esprit.autoloc.service.IVehiculeService;

import java.math.BigDecimal;
import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/vehicules")
public class VehiculeController {
    private final IVehiculeService vehiculeService;

    @PostMapping("/addVehicule")
    public Vehicule addVehicule(@RequestBody Vehicule vehicule) {
        return vehiculeService.addVehicule(vehicule);
    }

    @GetMapping("/getVehicules")
    public List<Vehicule> getAllVehicules() {
        return vehiculeService.retrieveAllVehicules();
    }

    @GetMapping("/search/marque")
    public List<Vehicule> rechercherParMarque(@RequestParam String marque) {
        return vehiculeService.rechercherParMarque(marque);
    }

    @GetMapping("/search/marque-contient")
    public List<Vehicule> rechercherParMarqueContenant(@RequestParam String texte) {
        return vehiculeService.rechercherParMarqueContenant(texte);
    }

    @GetMapping("/search/categorie")
    public List<Vehicule> rechercherParCategorie(@RequestParam CategorieVehicule categorie) {
        return vehiculeService.rechercherParCategorie(categorie);
    }

    @GetMapping("/search/disponibles")
    public List<Vehicule> rechercherDisponibles() {
        return vehiculeService.rechercherDisponibles();
    }

    @GetMapping("/search/tarif-superieur")
    public List<Vehicule> rechercherParTarifSuperieurA(@RequestParam BigDecimal tarif) {
        return vehiculeService.rechercherParTarifSuperieurA(tarif);
    }

    @GetMapping("/search/marque-disponible")
    public List<Vehicule> rechercherDisponiblesParMarque(@RequestParam String marque) {
        return vehiculeService.rechercherDisponiblesParMarque(marque);
    }

    @GetMapping("/getVehiculeId/{idv}")
    public Vehicule getVehiculeById(@PathVariable long idv) {
        return vehiculeService.retrieveVehicule(idv);
    }

    @DeleteMapping("/deleteVehicule/{idv}")
    public void deleteVehicule(@PathVariable long idv) {
        vehiculeService.removeVehicule(idv);
    }

    @PutMapping("/updateVehicule")
    public Vehicule updateVehicule(@RequestBody Vehicule vehicule) {
        return vehiculeService.updateVehicule(vehicule);
    }

    @PutMapping("/{idVehicule}/agence/{idAgence}")
    public Vehicule affecterVehicule(@PathVariable Long idVehicule, @PathVariable Long idAgence) {
        return vehiculeService.affecterVehicule(idVehicule, idAgence);
    }

    @PutMapping("/{idVehicule}/equipements/{idEquipement}")
    public Vehicule affecterEquipement(@PathVariable Long idVehicule, @PathVariable Long idEquipement) {
        return vehiculeService.affecterEquipement(idVehicule, idEquipement);
    }

    @DeleteMapping("/{idVehicule}/equipements/{idEquipement}")
    public Vehicule desaffecterEquipement(@PathVariable Long idVehicule, @PathVariable Long idEquipement) {
        return vehiculeService.desaffecterEquipement(idVehicule, idEquipement);
    }
}
