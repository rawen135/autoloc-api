package tn.esprit.autoloc.service;

import tn.esprit.autoloc.domain.Vehicule;
import tn.esprit.autoloc.domain.CategorieVehicule;

import java.math.BigDecimal;
import java.util.List;

public interface IVehiculeService {
    List<Vehicule> retrieveAllVehicules();
    Vehicule addVehicule(Vehicule v);
    Vehicule updateVehicule(Vehicule v);
    Vehicule retrieveVehicule(Long idVehicule);
    Vehicule retrieveById(Long id);
    void removeVehicule(Long idVehicule);
    List<Vehicule> addVehicules(List<Vehicule> vehicules);
    Vehicule affecterVehicule(Long idVehicule, Long idAgence);
    Vehicule affecterEquipement(Long idVehicule, Long idEquipement);
    Vehicule desaffecterEquipement(Long idVehicule, Long idEquipement);
    List<Vehicule> rechercherParMarque(String marque);
    List<Vehicule> rechercherParMarqueContenant(String texte);
    List<Vehicule> rechercherParCategorie(CategorieVehicule categorie);
    List<Vehicule> rechercherDisponibles();
    List<Vehicule> rechercherParTarifSuperieurA(BigDecimal tarif);
    List<Vehicule> rechercherDisponiblesParMarque(String marque);
}
