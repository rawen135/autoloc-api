package tn.esprit.autoloc.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import tn.esprit.autoloc.domain.Equipement;
import tn.esprit.autoloc.repository.EquipementRepository;

import java.util.List;

@Service
public class EquipementService implements IEquipementService {
    @Autowired
    EquipementRepository equipementRepo;

    @Override
    public List<Equipement> retrieveAllEquipements() {
        return (List<Equipement>) equipementRepo.findAll();
    }

    @Override
    public Equipement addEquipement(Equipement e) {
        return equipementRepo.save(e);
    }

    @Override
    public Equipement updateEquipement(Equipement e) {
        return equipementRepo.save(e);
    }

    @Override
    public Equipement retrieveEquipement(Long idEquipement) {
        return retrieveById(idEquipement);
    }

    @Override
    public Equipement retrieveById(Long id) {
        return equipementRepo.findById(id).orElse(null);
    }

    @Override
    public void removeEquipement(Long idEquipement) {
        equipementRepo.deleteById(idEquipement);
    }

    @Override
    public List<Equipement> addEquipements(List<Equipement> equipements) {
        return (List<Equipement>) equipementRepo.saveAll(equipements);
    }
}
