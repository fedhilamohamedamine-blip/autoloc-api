package tn.esprit.autoloc.autolocapi.dto;

import java.util.Objects;

public class AgenceDTO {
    private Long idAgence;
    private String nom;
    private String ville;
    private String adresse;
    private String telephone;

    public AgenceDTO() {
    }

    public AgenceDTO(Long idAgence, String nom, String ville, String adresse, String telephone) {
        this.idAgence = idAgence;
        this.nom = nom;
        this.ville = ville;
        this.adresse = adresse;
        this.telephone = telephone;
    }

    public Long getIdAgence() { return idAgence; }
    public void setIdAgence(Long idAgence) { this.idAgence = idAgence; }
    public String getNom() { return nom; }
    public void setNom(String nom) { this.nom = nom; }
    public String getVille() { return ville; }
    public void setVille(String ville) { this.ville = ville; }
    public String getAdresse() { return adresse; }
    public void setAdresse(String adresse) { this.adresse = adresse; }
    public String getTelephone() { return telephone; }
    public void setTelephone(String telephone) { this.telephone = telephone; }

    public Long idAgence() { return idAgence; }
    public String nom() { return nom; }
    public String ville() { return ville; }
    public String adresse() { return adresse; }
    public String telephone() { return telephone; }

    @Override
    public boolean equals(Object other) {
        if (this == other) return true;
        if (other == null || getClass() != other.getClass()) return false;
        AgenceDTO that = (AgenceDTO) other;
        return Objects.equals(idAgence, that.idAgence)
                && Objects.equals(nom, that.nom)
                && Objects.equals(ville, that.ville)
                && Objects.equals(adresse, that.adresse)
                && Objects.equals(telephone, that.telephone);
    }

    @Override
    public int hashCode() {
        return Objects.hash(idAgence, nom, ville, adresse, telephone);
    }

    @Override
    public String toString() {
        return "AgenceDTO[idAgence=" + idAgence + ", nom=" + nom + ", ville=" + ville
                + ", adresse=" + adresse + ", telephone=" + telephone + "]";
    }
}
