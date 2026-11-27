package tn.esprit.autoloc.autolocapi.dto;

import java.time.LocalDate;
import tn.esprit.autoloc.autolocapi.domain.StatutReservation;

public record ReservationDTO(
        Long idReservation,
        LocalDate dateDebut,
        LocalDate dateFin,
        StatutReservation statut,
        Long idClient,
        Long idVehicule,
        Long idContrat) {
}
