package tn.esprit.autoloc.autolocapi.dto;

import java.math.BigDecimal;
import java.util.List;
import java.util.Objects;
import tn.esprit.autoloc.autolocapi.domain.CategorieVehicule;
import tn.esprit.autoloc.autolocapi.domain.StatutVehicule;

public class VehiculeDTO {
    private Long idVehicule;
    private String immatriculation;
    private String marque;
    private String modele;
    private CategorieVehicule categorie;
    private BigDecimal tarifJournalier;
    private StatutVehicule statut;
    private Long idAgence;
    private List<Long> idsEquipements;

    public VehiculeDTO() {
    }

    public VehiculeDTO(Long idVehicule, String immatriculation, String marque, String modele,
                       CategorieVehicule categorie, BigDecimal tarifJournalier, StatutVehicule statut,
                       Long idAgence, List<Long> idsEquipements) {
        this.idVehicule = idVehicule;
        this.immatriculation = immatriculation;
        this.marque = marque;
        this.modele = modele;
        this.categorie = categorie;
        this.tarifJournalier = tarifJournalier;
        this.statut = statut;
        this.idAgence = idAgence;
        this.idsEquipements = idsEquipements;
    }

    public Long getIdVehicule() { return idVehicule; }
    public void setIdVehicule(Long idVehicule) { this.idVehicule = idVehicule; }
    public String getImmatriculation() { return immatriculation; }
    public void setImmatriculation(String immatriculation) { this.immatriculation = immatriculation; }
    public String getMarque() { return marque; }
    public void setMarque(String marque) { this.marque = marque; }
    public String getModele() { return modele; }
    public void setModele(String modele) { this.modele = modele; }
    public CategorieVehicule getCategorie() { return categorie; }
    public void setCategorie(CategorieVehicule categorie) { this.categorie = categorie; }
    public BigDecimal getTarifJournalier() { return tarifJournalier; }
    public void setTarifJournalier(BigDecimal tarifJournalier) { this.tarifJournalier = tarifJournalier; }
    public StatutVehicule getStatut() { return statut; }
    public void setStatut(StatutVehicule statut) { this.statut = statut; }
    public Long getIdAgence() { return idAgence; }
    public void setIdAgence(Long idAgence) { this.idAgence = idAgence; }
    public List<Long> getIdsEquipements() { return idsEquipements; }
    public void setIdsEquipements(List<Long> idsEquipements) { this.idsEquipements = idsEquipements; }

    public Long idVehicule() { return idVehicule; }
    public String immatriculation() { return immatriculation; }
    public String marque() { return marque; }
    public String modele() { return modele; }
    public CategorieVehicule categorie() { return categorie; }
    public BigDecimal tarifJournalier() { return tarifJournalier; }
    public StatutVehicule statut() { return statut; }
    public Long idAgence() { return idAgence; }
    public List<Long> idsEquipements() { return idsEquipements; }

    @Override
    public boolean equals(Object other) {
        if (this == other) return true;
        if (other == null || getClass() != other.getClass()) return false;
        VehiculeDTO that = (VehiculeDTO) other;
        return Objects.equals(idVehicule, that.idVehicule)
                && Objects.equals(immatriculation, that.immatriculation)
                && Objects.equals(marque, that.marque)
                && Objects.equals(modele, that.modele)
                && categorie == that.categorie
                && Objects.equals(tarifJournalier, that.tarifJournalier)
                && statut == that.statut
                && Objects.equals(idAgence, that.idAgence)
                && Objects.equals(idsEquipements, that.idsEquipements);
    }

    @Override
    public int hashCode() {
        return Objects.hash(idVehicule, immatriculation, marque, modele, categorie, tarifJournalier,
                statut, idAgence, idsEquipements);
    }

    @Override
    public String toString() {
        return "VehiculeDTO[idVehicule=" + idVehicule + ", immatriculation=" + immatriculation
                + ", marque=" + marque + ", modele=" + modele + ", categorie=" + categorie
                + ", tarifJournalier=" + tarifJournalier + ", statut=" + statut + ", idAgence="
                + idAgence + ", idsEquipements=" + idsEquipements + "]";
    }
}
