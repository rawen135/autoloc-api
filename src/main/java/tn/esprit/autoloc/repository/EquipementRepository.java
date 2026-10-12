package tn.esprit.autoloc.repository;

import org.springframework.stereotype.Repository;
import org.springframework.data.repository.CrudRepository;
import tn.esprit.autoloc.domain.Equipement;

@Repository
public interface EquipementRepository extends CrudRepository<Equipement, Long> {
}
