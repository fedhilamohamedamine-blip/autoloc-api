package tn.esprit.autoloc.autolocapi.dto;

import java.util.Objects;

public class EquipementDTO {
    private Long idEquipement;
    private String libelle;

    public EquipementDTO() {
    }

    public EquipementDTO(Long idEquipement, String libelle) {
        this.idEquipement = idEquipement;
        this.libelle = libelle;
    }

    public Long getIdEquipement() { return idEquipement; }
    public void setIdEquipement(Long idEquipement) { this.idEquipement = idEquipement; }
    public String getLibelle() { return libelle; }
    public void setLibelle(String libelle) { this.libelle = libelle; }

    public Long idEquipement() { return idEquipement; }
    public String libelle() { return libelle; }

    @Override
    public boolean equals(Object other) {
        if (this == other) return true;
        if (other == null || getClass() != other.getClass()) return false;
        EquipementDTO that = (EquipementDTO) other;
        return Objects.equals(idEquipement, that.idEquipement) && Objects.equals(libelle, that.libelle);
    }

    @Override
    public int hashCode() {
        return Objects.hash(idEquipement, libelle);
    }

    @Override
    public String toString() {
        return "EquipementDTO[idEquipement=" + idEquipement + ", libelle=" + libelle + "]";
    }
}
