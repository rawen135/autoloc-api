package tn.esprit.autoloc.repository;

import org.springframework.stereotype.Repository;
import org.springframework.data.repository.CrudRepository;
import tn.esprit.autoloc.domain.Agence;

import java.util.List;

@Repository
public interface agenceRepository extends CrudRepository<Agence, Long> {
    List<Agence> findByVille(String ville);
}
