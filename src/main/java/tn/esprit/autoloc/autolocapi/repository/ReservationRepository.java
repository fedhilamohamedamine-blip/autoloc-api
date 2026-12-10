package tn.esprit.autoloc.autolocapi.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.esprit.autoloc.autolocapi.domain.Reservation;

import java.time.LocalDate;
import java.util.List;

public interface ReservationRepository extends JpaRepository<Reservation, Long> {

    List<Reservation> findByDateDebutAfter(LocalDate date);

    List<Reservation> findByDateFinBefore(LocalDate date);

    List<Reservation> findByClient_IdClient(Long idClient);

    long countByClient_IdClient(Long idClient);
}
