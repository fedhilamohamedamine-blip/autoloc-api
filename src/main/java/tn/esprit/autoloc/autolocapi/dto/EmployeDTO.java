package tn.esprit.autoloc.autolocapi.dto;

import tn.esprit.autoloc.autolocapi.domain.RoleEmploye;

public record EmployeDTO(
        Long idEmploye,
        String nom,
        String prenom,
        RoleEmploye role,
        AgenceDTO agence) {
}
