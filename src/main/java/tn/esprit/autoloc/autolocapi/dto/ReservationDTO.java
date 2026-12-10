package tn.esprit.autoloc.autolocapi.dto;

import java.time.LocalDate;
import java.util.Objects;
import tn.esprit.autoloc.autolocapi.domain.StatutReservation;

public class ReservationDTO {
    private Long idReservation;
    private LocalDate dateDebut;
    private LocalDate dateFin;
    private StatutReservation statut;
    private Long idClient;
    private Long idVehicule;
    private Long idContrat;

    public ReservationDTO() {
    }

    public ReservationDTO(Long idReservation, LocalDate dateDebut, LocalDate dateFin,
                          StatutReservation statut, Long idClient, Long idVehicule, Long idContrat) {
        this.idReservation = idReservation;
        this.dateDebut = dateDebut;
        this.dateFin = dateFin;
        this.statut = statut;
        this.idClient = idClient;
        this.idVehicule = idVehicule;
        this.idContrat = idContrat;
    }

    public Long getIdReservation() { return idReservation; }
    public void setIdReservation(Long idReservation) { this.idReservation = idReservation; }
    public LocalDate getDateDebut() { return dateDebut; }
    public void setDateDebut(LocalDate dateDebut) { this.dateDebut = dateDebut; }
    public LocalDate getDateFin() { return dateFin; }
    public void setDateFin(LocalDate dateFin) { this.dateFin = dateFin; }
    public StatutReservation getStatut() { return statut; }
    public void setStatut(StatutReservation statut) { this.statut = statut; }
    public Long getIdClient() { return idClient; }
    public void setIdClient(Long idClient) { this.idClient = idClient; }
    public Long getIdVehicule() { return idVehicule; }
    public void setIdVehicule(Long idVehicule) { this.idVehicule = idVehicule; }
    public Long getIdContrat() { return idContrat; }
    public void setIdContrat(Long idContrat) { this.idContrat = idContrat; }

    public Long idReservation() { return idReservation; }
    public LocalDate dateDebut() { return dateDebut; }
    public LocalDate dateFin() { return dateFin; }
    public StatutReservation statut() { return statut; }
    public Long idClient() { return idClient; }
    public Long idVehicule() { return idVehicule; }
    public Long idContrat() { return idContrat; }

    @Override
    public boolean equals(Object other) {
        if (this == other) return true;
        if (other == null || getClass() != other.getClass()) return false;
        ReservationDTO that = (ReservationDTO) other;
        return Objects.equals(idReservation, that.idReservation)
                && Objects.equals(dateDebut, that.dateDebut)
                && Objects.equals(dateFin, that.dateFin)
                && statut == that.statut
                && Objects.equals(idClient, that.idClient)
                && Objects.equals(idVehicule, that.idVehicule)
                && Objects.equals(idContrat, that.idContrat);
    }

    @Override
    public int hashCode() {
        return Objects.hash(idReservation, dateDebut, dateFin, statut, idClient, idVehicule, idContrat);
    }

    @Override
    public String toString() {
        return "ReservationDTO[idReservation=" + idReservation + ", dateDebut=" + dateDebut
                + ", dateFin=" + dateFin + ", statut=" + statut + ", idClient=" + idClient
                + ", idVehicule=" + idVehicule + ", idContrat=" + idContrat + "]";
    }
}
