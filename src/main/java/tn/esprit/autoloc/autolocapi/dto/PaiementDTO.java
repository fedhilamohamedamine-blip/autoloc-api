package tn.esprit.autoloc.autolocapi.dto;

import java.math.BigDecimal;
import java.time.LocalDate;
import tn.esprit.autoloc.autolocapi.domain.ModePaiement;

public record PaiementDTO(
        Long idPaiement,
        BigDecimal montant,
        LocalDate datePaiement,
        ModePaiement modePaiement,
        Long idContrat) {
}
