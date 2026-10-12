package tn.esprit.autoloc.repository;

import org.springframework.stereotype.Repository;
import org.springframework.data.repository.CrudRepository;
import tn.esprit.autoloc.domain.Reservation;

@Repository
public interface Reservationrepository extends CrudRepository<Reservation, Long> {
}
