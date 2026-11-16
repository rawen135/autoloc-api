package tn.esprit.autoloc.service;

import tn.esprit.autoloc.domain.Agence;

import java.util.List;

public interface IagenceService {
    List<Agence> retrieveAllAgences();
    Agence addAgence(Agence a);
    Agence updateAgence(Agence a);
    Agence retrieveAgence(Long idAgence);
    Agence retrieveById(Long id);
    void removeAgence(Long idAgence);
    List<Agence> addAgences(List<Agence> agences);
    List<Agence> rechercherParVille(String ville);
}
