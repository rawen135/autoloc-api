package tn.esprit.autoloc.service;

import tn.esprit.autoloc.domain.Reservation;

import java.time.LocalDate;
import java.util.List;

public interface IReservationService {
    List<Reservation> retrieveAllReservations();
    Reservation addReservation(Reservation r);
    Reservation updateReservation(Reservation r);
    Reservation retrieveReservation(Long idReservation);
    Reservation retrieveById(Long id);
    void removeReservation(Long idReservation);
    List<Reservation> addReservations(List<Reservation> reservations);
    List<Reservation> rechercherAvecDateDebutApres(LocalDate dateDebut);
}
