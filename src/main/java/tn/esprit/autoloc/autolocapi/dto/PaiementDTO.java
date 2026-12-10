package tn.esprit.autoloc.autolocapi.dto;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Objects;
import tn.esprit.autoloc.autolocapi.domain.ModePaiement;

public class PaiementDTO {
    private Long idPaiement;
    private BigDecimal montant;
    private LocalDate datePaiement;
    private ModePaiement modePaiement;
    private Long idContrat;

    public PaiementDTO() {
    }

    public PaiementDTO(Long idPaiement, BigDecimal montant, LocalDate datePaiement,
                       ModePaiement modePaiement, Long idContrat) {
        this.idPaiement = idPaiement;
        this.montant = montant;
        this.datePaiement = datePaiement;
        this.modePaiement = modePaiement;
        this.idContrat = idContrat;
    }

    public Long getIdPaiement() { return idPaiement; }
    public void setIdPaiement(Long idPaiement) { this.idPaiement = idPaiement; }
    public BigDecimal getMontant() { return montant; }
    public void setMontant(BigDecimal montant) { this.montant = montant; }
    public LocalDate getDatePaiement() { return datePaiement; }
    public void setDatePaiement(LocalDate datePaiement) { this.datePaiement = datePaiement; }
    public ModePaiement getModePaiement() { return modePaiement; }
    public void setModePaiement(ModePaiement modePaiement) { this.modePaiement = modePaiement; }
    public Long getIdContrat() { return idContrat; }
    public void setIdContrat(Long idContrat) { this.idContrat = idContrat; }

    public Long idPaiement() { return idPaiement; }
    public BigDecimal montant() { return montant; }
    public LocalDate datePaiement() { return datePaiement; }
    public ModePaiement modePaiement() { return modePaiement; }
    public Long idContrat() { return idContrat; }

    @Override
    public boolean equals(Object other) {
        if (this == other) return true;
        if (other == null || getClass() != other.getClass()) return false;
        PaiementDTO that = (PaiementDTO) other;
        return Objects.equals(idPaiement, that.idPaiement)
                && Objects.equals(montant, that.montant)
                && Objects.equals(datePaiement, that.datePaiement)
                && modePaiement == that.modePaiement
                && Objects.equals(idContrat, that.idContrat);
    }

    @Override
    public int hashCode() {
        return Objects.hash(idPaiement, montant, datePaiement, modePaiement, idContrat);
    }

    @Override
    public String toString() {
        return "PaiementDTO[idPaiement=" + idPaiement + ", montant=" + montant
                + ", datePaiement=" + datePaiement + ", modePaiement=" + modePaiement
                + ", idContrat=" + idContrat + "]";
    }
}
