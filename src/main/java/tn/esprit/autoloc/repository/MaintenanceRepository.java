package tn.esprit.autoloc.repository;

import org.springframework.stereotype.Repository;
import org.springframework.data.repository.CrudRepository;
import tn.esprit.autoloc.domain.Maintenance;

@Repository
public interface MaintenanceRepository extends CrudRepository<Maintenance, Long> {
}
