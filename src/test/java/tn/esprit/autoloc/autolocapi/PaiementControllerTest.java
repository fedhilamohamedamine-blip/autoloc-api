package tn.esprit.autoloc.autolocapi;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.transaction.annotation.Transactional;
import tn.esprit.autoloc.autolocapi.controller.PaiementController;
import tn.esprit.autoloc.autolocapi.domain.Contrat;
import tn.esprit.autoloc.autolocapi.domain.ModePaiement;
import tn.esprit.autoloc.autolocapi.dto.PaiementDTO;
import tn.esprit.autoloc.autolocapi.repository.ContratRepository;

import java.math.BigDecimal;
import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@Transactional
class PaiementControllerTest {

    @Autowired
    private PaiementController paiementController;

    @Autowired
    private ContratRepository contratRepository;

    @Test
    void crudOperationsPreserveAmountAndContractId() {
        Contrat contrat = new Contrat();
        contrat.setDateSignature(LocalDate.of(2026, 1, 10));
        contrat.setMontantTotal(new BigDecimal("1250.50"));
        contrat.setValide(true);
        contrat = contratRepository.save(contrat);

        PaiementDTO created = paiementController.create(new PaiementDTO(
                null,
                new BigDecimal("1250.50"),
                LocalDate.of(2026, 1, 15),
                ModePaiement.CARTE,
                contrat.getIdContrat()));

        assertNotNull(created.idPaiement());
        assertEquals(new BigDecimal("1250.50"), created.montant());
        assertEquals(contrat.getIdContrat(), created.idContrat());
        assertTrue(paiementController.getAll().contains(created));
        assertEquals(created, paiementController.getById(created.idPaiement()).getBody());

        ResponseEntity<PaiementDTO> updatedResponse = paiementController.update(
                created.idPaiement(),
                new PaiementDTO(
                        null,
                        new BigDecimal("1000.25"),
                        LocalDate.of(2026, 1, 16),
                        ModePaiement.VIREMENT,
                        contrat.getIdContrat()));

        assertEquals(HttpStatus.OK, updatedResponse.getStatusCode());
        assertNotNull(updatedResponse.getBody());
        assertEquals(created.idPaiement(), updatedResponse.getBody().idPaiement());
        assertEquals(new BigDecimal("1000.25"), updatedResponse.getBody().montant());
        assertEquals(contrat.getIdContrat(), updatedResponse.getBody().idContrat());

        assertEquals(HttpStatus.NO_CONTENT, paiementController.delete(created.idPaiement()).getStatusCode());
        assertEquals(HttpStatus.NOT_FOUND, paiementController.getById(created.idPaiement()).getStatusCode());
    }
}
