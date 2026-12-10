package tn.esprit.autoloc.autolocapi.dto;

import java.time.LocalDate;
import java.util.Objects;

public class MaintenanceDTO {
    private Long idMaintenance;
    private LocalDate dateDebut;
    private LocalDate dateFin;
    private String description;
    private Long idVehicule;

    public MaintenanceDTO() {
    }

    public MaintenanceDTO(Long idMaintenance, LocalDate dateDebut, LocalDate dateFin,
                          String description, Long idVehicule) {
        this.idMaintenance = idMaintenance;
        this.dateDebut = dateDebut;
        this.dateFin = dateFin;
        this.description = description;
        this.idVehicule = idVehicule;
    }

    public Long getIdMaintenance() { return idMaintenance; }
    public void setIdMaintenance(Long idMaintenance) { this.idMaintenance = idMaintenance; }
    public LocalDate getDateDebut() { return dateDebut; }
    public void setDateDebut(LocalDate dateDebut) { this.dateDebut = dateDebut; }
    public LocalDate getDateFin() { return dateFin; }
    public void setDateFin(LocalDate dateFin) { this.dateFin = dateFin; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public Long getIdVehicule() { return idVehicule; }
    public void setIdVehicule(Long idVehicule) { this.idVehicule = idVehicule; }

    public Long idMaintenance() { return idMaintenance; }
    public LocalDate dateDebut() { return dateDebut; }
    public LocalDate dateFin() { return dateFin; }
    public String description() { return description; }
    public Long idVehicule() { return idVehicule; }

    @Override
    public boolean equals(Object other) {
        if (this == other) return true;
        if (other == null || getClass() != other.getClass()) return false;
        MaintenanceDTO that = (MaintenanceDTO) other;
        return Objects.equals(idMaintenance, that.idMaintenance)
                && Objects.equals(dateDebut, that.dateDebut)
                && Objects.equals(dateFin, that.dateFin)
                && Objects.equals(description, that.description)
                && Objects.equals(idVehicule, that.idVehicule);
    }

    @Override
    public int hashCode() {
        return Objects.hash(idMaintenance, dateDebut, dateFin, description, idVehicule);
    }

    @Override
    public String toString() {
        return "MaintenanceDTO[idMaintenance=" + idMaintenance + ", dateDebut=" + dateDebut
                + ", dateFin=" + dateFin + ", description=" + description + ", idVehicule="
                + idVehicule + "]";
    }
}
