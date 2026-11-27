package tn.esprit.autoloc.autolocapi.dto;

public record AgenceDTO(
        Long idAgence,
        String nom,
        String ville,
        String adresse,
        String telephone) {
}
