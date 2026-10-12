package tn.esprit.autoloc.repository;

import org.springframework.stereotype.Repository;
import org.springframework.data.repository.CrudRepository;
import tn.esprit.autoloc.domain.Employe;

@Repository
public interface EmployeeRepository extends CrudRepository<Employe, Long> {
}
