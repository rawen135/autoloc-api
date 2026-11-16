package tn.esprit.autoloc.service;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;
import tn.esprit.autoloc.domain.Agence;
import tn.esprit.autoloc.domain.CategorieVehicule;
import tn.esprit.autoloc.domain.Equipement;
import tn.esprit.autoloc.domain.StatutVehicule;
import tn.esprit.autoloc.domain.Vehicule;
import tn.esprit.autoloc.repository.EquipementRepository;
import tn.esprit.autoloc.repository.VehiculeRepository;
import tn.esprit.autoloc.repository.agenceRepository;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.math.BigDecimal;

@Service
@RequiredArgsConstructor
public class VehiculeService implements IVehiculeService {
    private final VehiculeRepository vehiculeRepo;
    private final agenceRepository agenceRepo;
    private final EquipementRepository equipementRepo;

    @Override
    public List<Vehicule> retrieveAllVehicules() {
        return (List<Vehicule>) vehiculeRepo.findAll();
    }

    @Override
    public Vehicule addVehicule(Vehicule v) {
        return vehiculeRepo.save(v);
    }

    @Override
    public Vehicule updateVehicule(Vehicule v) {
        return vehiculeRepo.save(v);
    }

    @Override
    public Vehicule retrieveVehicule(Long idVehicule) {
        return retrieveById(idVehicule);
    }

    @Override
    public Vehicule retrieveById(Long id) {
        return vehiculeRepo.findById(id).orElse(null);
    }

    @Override
    public void removeVehicule(Long idVehicule) {
        vehiculeRepo.deleteById(idVehicule);
    }

    @Override
    public List<Vehicule> addVehicules(List<Vehicule> vehicules) {
        return (List<Vehicule>) vehiculeRepo.saveAll(vehicules);
    }

    @Override
    public List<Vehicule> rechercherParMarque(String marque) {
        return vehiculeRepo.findByMarque(marque);
    }

    @Override
    public List<Vehicule> rechercherParMarqueContenant(String texte) {
        return vehiculeRepo.findByMarqueContaining(texte);
    }

    @Override
    public List<Vehicule> rechercherParCategorie(CategorieVehicule categorie) {
        return vehiculeRepo.findByCategorie(categorie);
    }

    @Override
    public List<Vehicule> rechercherDisponibles() {
        return vehiculeRepo.findByStatut(StatutVehicule.DISPONIBLE);
    }

    @Override
    public List<Vehicule> rechercherParTarifSuperieurA(BigDecimal tarif) {
        return vehiculeRepo.findByTarifJournalierGreaterThan(tarif);
    }

    @Override
    public List<Vehicule> rechercherDisponiblesParMarque(String marque) {
        return vehiculeRepo.findByMarqueAndStatut(marque, StatutVehicule.DISPONIBLE);
    }

    @Override
    @Transactional
    public Vehicule affecterVehicule(Long idVehicule, Long idAgence) {
        Vehicule vehicule = vehiculeRepo.findById(idVehicule)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Véhicule introuvable : " + idVehicule));
        Agence agence = agenceRepo.findById(idAgence)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Agence introuvable : " + idAgence));
        vehicule.setAgence(agence);
        return vehiculeRepo.save(vehicule);
    }

    @Override
    @Transactional
    public Vehicule affecterEquipement(Long idVehicule, Long idEquipement) {
        Vehicule vehicule = vehiculeRepo.findById(idVehicule)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Véhicule introuvable : " + idVehicule));
        Equipement equipement = equipementRepo.findById(idEquipement)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Équipement introuvable : " + idEquipement));

        if (vehicule.getEquipements() == null) {
            vehicule.setEquipements(new ArrayList<>());
        }
        if (vehicule.getEquipements().stream().noneMatch(e ->
                Objects.equals(e.getIdEquipement(), idEquipement))) {
            vehicule.getEquipements().add(equipement);
        }
        if (equipement.getVehicules() == null) {
            equipement.setVehicules(new ArrayList<>());
        }
        if (equipement.getVehicules().stream().noneMatch(v ->
                Objects.equals(v.getIdVehicule(), idVehicule))) {
            equipement.getVehicules().add(vehicule);
        }

        return vehiculeRepo.save(vehicule);
    }

    @Override
    @Transactional
    public Vehicule desaffecterEquipement(Long idVehicule, Long idEquipement) {
        Vehicule vehicule = vehiculeRepo.findById(idVehicule)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Véhicule introuvable : " + idVehicule));
        Equipement equipement = equipementRepo.findById(idEquipement)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Équipement introuvable : " + idEquipement));

        if (vehicule.getEquipements() != null) {
            vehicule.getEquipements().removeIf(e ->
                    Objects.equals(e.getIdEquipement(), idEquipement));
        }
        if (equipement.getVehicules() != null) {
            equipement.getVehicules().removeIf(v ->
                    Objects.equals(v.getIdVehicule(), idVehicule));
        }

        return vehiculeRepo.save(vehicule);
    }
}
