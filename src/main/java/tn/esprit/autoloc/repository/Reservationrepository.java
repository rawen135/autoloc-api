package tn.esprit.autoloc.repository;

import org.springframework.stereotype.Repository;
import org.springframework.data.repository.CrudRepository;
import tn.esprit.autoloc.domain.Reservation;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface Reservationrepository extends CrudRepository<Reservation, Long> {
    List<Reservation> findByDateDebutAfter(LocalDate dateDebut);
}
