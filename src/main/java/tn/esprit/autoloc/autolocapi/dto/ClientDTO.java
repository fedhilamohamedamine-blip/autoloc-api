package tn.esprit.autoloc.autolocapi.dto;

import java.time.LocalDate;
import java.util.Objects;

public class ClientDTO {
    private Long idClient;
    private String nom;
    private String prenom;
    private String email;
    private String telephone;
    private String numPermis;
    private LocalDate dateInscription;

    public ClientDTO() {
    }

    public ClientDTO(Long idClient, String nom, String prenom, String email, String telephone,
                     String numPermis, LocalDate dateInscription) {
        this.idClient = idClient;
        this.nom = nom;
        this.prenom = prenom;
        this.email = email;
        this.telephone = telephone;
        this.numPermis = numPermis;
        this.dateInscription = dateInscription;
    }

    public Long getIdClient() { return idClient; }
    public void setIdClient(Long idClient) { this.idClient = idClient; }
    public String getNom() { return nom; }
    public void setNom(String nom) { this.nom = nom; }
    public String getPrenom() { return prenom; }
    public void setPrenom(String prenom) { this.prenom = prenom; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getTelephone() { return telephone; }
    public void setTelephone(String telephone) { this.telephone = telephone; }
    public String getNumPermis() { return numPermis; }
    public void setNumPermis(String numPermis) { this.numPermis = numPermis; }
    public LocalDate getDateInscription() { return dateInscription; }
    public void setDateInscription(LocalDate dateInscription) { this.dateInscription = dateInscription; }

    public Long idClient() { return idClient; }
    public String nom() { return nom; }
    public String prenom() { return prenom; }
    public String email() { return email; }
    public String telephone() { return telephone; }
    public String numPermis() { return numPermis; }
    public LocalDate dateInscription() { return dateInscription; }

    @Override
    public boolean equals(Object other) {
        if (this == other) return true;
        if (other == null || getClass() != other.getClass()) return false;
        ClientDTO that = (ClientDTO) other;
        return Objects.equals(idClient, that.idClient)
                && Objects.equals(nom, that.nom)
                && Objects.equals(prenom, that.prenom)
                && Objects.equals(email, that.email)
                && Objects.equals(telephone, that.telephone)
                && Objects.equals(numPermis, that.numPermis)
                && Objects.equals(dateInscription, that.dateInscription);
    }

    @Override
    public int hashCode() {
        return Objects.hash(idClient, nom, prenom, email, telephone, numPermis, dateInscription);
    }

    @Override
    public String toString() {
        return "ClientDTO[idClient=" + idClient + ", nom=" + nom + ", prenom=" + prenom
                + ", email=" + email + ", telephone=" + telephone + ", numPermis=" + numPermis
                + ", dateInscription=" + dateInscription + "]";
    }
}
