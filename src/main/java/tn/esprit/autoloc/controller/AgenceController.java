package tn.esprit.autoloc.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.domain.Agence;
import tn.esprit.autoloc.service.IagenceService;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/agences")
public class AgenceController {
    private final IagenceService agenceService;

    @PostMapping("/addAgence")
    public Agence addAgence(@RequestBody Agence agence) {
        return agenceService.addAgence(agence);
    }

    @GetMapping("/getAgences")
    public List<Agence> getAllAgences() {
        return agenceService.retrieveAllAgences();
    }

    @GetMapping("/search/ville")
    public List<Agence> rechercherParVille(@RequestParam String ville) {
        return agenceService.rechercherParVille(ville);
    }

    @GetMapping("/getAgenceId/{ida}")
    public Agence getAgenceById(@PathVariable long ida) {
        return agenceService.retrieveAgence(ida);
    }

    @DeleteMapping("/deleteAgence/{ida}")
    public void deleteAgence(@PathVariable long ida) {
        agenceService.removeAgence(ida);
    }

    @PutMapping("/updateAgence")
    public Agence updateAgence(@RequestBody Agence agence) {
        return agenceService.updateAgence(agence);
    }
}
