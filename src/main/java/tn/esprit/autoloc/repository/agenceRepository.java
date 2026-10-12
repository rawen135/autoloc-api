package tn.esprit.autoloc.repository;

import org.springframework.stereotype.Repository;
import org.springframework.data.repository.CrudRepository;
import tn.esprit.autoloc.domain.Agence;

@Repository
public interface agenceRepository extends CrudRepository<Agence, Long> {
}
