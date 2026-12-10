package tn.esprit.autoloc.autolocapi.dto;

import java.util.Objects;
import tn.esprit.autoloc.autolocapi.domain.RoleEmploye;

public class EmployeDTO {
    private Long idEmploye;
    private String nom;
    private String prenom;
    private RoleEmploye role;
    private AgenceDTO agence;

    public EmployeDTO() {
    }

    public EmployeDTO(Long idEmploye, String nom, String prenom, RoleEmploye role, AgenceDTO agence) {
        this.idEmploye = idEmploye;
        this.nom = nom;
        this.prenom = prenom;
        this.role = role;
        this.agence = agence;
    }

    public Long getIdEmploye() { return idEmploye; }
    public void setIdEmploye(Long idEmploye) { this.idEmploye = idEmploye; }
    public String getNom() { return nom; }
    public void setNom(String nom) { this.nom = nom; }
    public String getPrenom() { return prenom; }
    public void setPrenom(String prenom) { this.prenom = prenom; }
    public RoleEmploye getRole() { return role; }
    public void setRole(RoleEmploye role) { this.role = role; }
    public AgenceDTO getAgence() { return agence; }
    public void setAgence(AgenceDTO agence) { this.agence = agence; }

    public Long idEmploye() { return idEmploye; }
    public String nom() { return nom; }
    public String prenom() { return prenom; }
    public RoleEmploye role() { return role; }
    public AgenceDTO agence() { return agence; }

    @Override
    public boolean equals(Object other) {
        if (this == other) return true;
        if (other == null || getClass() != other.getClass()) return false;
        EmployeDTO that = (EmployeDTO) other;
        return Objects.equals(idEmploye, that.idEmploye)
                && Objects.equals(nom, that.nom)
                && Objects.equals(prenom, that.prenom)
                && role == that.role
                && Objects.equals(agence, that.agence);
    }

    @Override
    public int hashCode() {
        return Objects.hash(idEmploye, nom, prenom, role, agence);
    }

    @Override
    public String toString() {
        return "EmployeDTO[idEmploye=" + idEmploye + ", nom=" + nom + ", prenom=" + prenom
                + ", role=" + role + ", agence=" + agence + "]";
    }
}
