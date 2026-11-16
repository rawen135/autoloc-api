package tn.esprit.autoloc.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.autoloc.domain.Agence;
import tn.esprit.autoloc.repository.agenceRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AgenceService implements IagenceService {
    private final agenceRepository agenceRepo;

    @Override
    public List<Agence> retrieveAllAgences() {
        return (List<Agence>) agenceRepo.findAll();
    }

    @Override
    public Agence addAgence(Agence a) {
        return agenceRepo.save(a);
    }

    @Override
    public Agence updateAgence(Agence a) {
        return agenceRepo.save(a);
    }

    @Override
    public Agence retrieveAgence(Long idAgence) {
        return retrieveById(idAgence);
    }

    @Override
    public Agence retrieveById(Long id) {
        return agenceRepo.findById(id).orElse(null);
    }

    @Override
    public void removeAgence(Long idAgence) {
        agenceRepo.deleteById(idAgence);
    }

    @Override
    public List<Agence> addAgences(List<Agence> agences) {
        return (List<Agence>) agenceRepo.saveAll(agences);
    }

    @Override
    public List<Agence> rechercherParVille(String ville) {
        return agenceRepo.findByVille(ville);
    }
}
