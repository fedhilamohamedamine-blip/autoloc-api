package tn.esprit.autoloc.autolocapi.dto;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Objects;

public class ContratDTO {
    private Long idContrat;
    private LocalDate dateSignature;
    private BigDecimal montantTotal;
    private boolean valide;

    public ContratDTO() {
    }

    public ContratDTO(Long idContrat, LocalDate dateSignature, BigDecimal montantTotal, boolean valide) {
        this.idContrat = idContrat;
        this.dateSignature = dateSignature;
        this.montantTotal = montantTotal;
        this.valide = valide;
    }

    public Long getIdContrat() { return idContrat; }
    public void setIdContrat(Long idContrat) { this.idContrat = idContrat; }
    public LocalDate getDateSignature() { return dateSignature; }
    public void setDateSignature(LocalDate dateSignature) { this.dateSignature = dateSignature; }
    public BigDecimal getMontantTotal() { return montantTotal; }
    public void setMontantTotal(BigDecimal montantTotal) { this.montantTotal = montantTotal; }
    public boolean isValide() { return valide; }
    public void setValide(boolean valide) { this.valide = valide; }

    public Long idContrat() { return idContrat; }
    public LocalDate dateSignature() { return dateSignature; }
    public BigDecimal montantTotal() { return montantTotal; }
    public boolean valide() { return valide; }

    @Override
    public boolean equals(Object other) {
        if (this == other) return true;
        if (other == null || getClass() != other.getClass()) return false;
        ContratDTO that = (ContratDTO) other;
        return valide == that.valide
                && Objects.equals(idContrat, that.idContrat)
                && Objects.equals(dateSignature, that.dateSignature)
                && Objects.equals(montantTotal, that.montantTotal);
    }

    @Override
    public int hashCode() {
        return Objects.hash(idContrat, dateSignature, montantTotal, valide);
    }

    @Override
    public String toString() {
        return "ContratDTO[idContrat=" + idContrat + ", dateSignature=" + dateSignature
                + ", montantTotal=" + montantTotal + ", valide=" + valide + "]";
    }
}
