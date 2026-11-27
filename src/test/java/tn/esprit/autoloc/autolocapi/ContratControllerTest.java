package tn.esprit.autoloc.autolocapi;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.transaction.annotation.Transactional;
import tn.esprit.autoloc.autolocapi.controller.ContratController;
import tn.esprit.autoloc.autolocapi.dto.ContratDTO;

import java.math.BigDecimal;
import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@Transactional
class ContratControllerTest {

    @Autowired
    private ContratController contratController;

    @Test
    void crudOperationsUseContratDto() {
        ContratDTO created = contratController.create(new ContratDTO(
                null,
                LocalDate.of(2026, 1, 15),
                new BigDecimal("1250.50"),
                true));

        assertNotNull(created.idContrat());
        assertTrue(contratController.getAll().contains(created));
        assertEquals(created, contratController.getById(created.idContrat()).getBody());

        ResponseEntity<ContratDTO> updatedResponse = contratController.update(
                created.idContrat(),
                new ContratDTO(null, LocalDate.of(2026, 2, 20), new BigDecimal("1500.00"), false));

        assertEquals(HttpStatus.OK, updatedResponse.getStatusCode());
        assertNotNull(updatedResponse.getBody());
        assertEquals(created.idContrat(), updatedResponse.getBody().idContrat());
        assertEquals(new BigDecimal("1500.00"), updatedResponse.getBody().montantTotal());
        assertFalse(updatedResponse.getBody().valide());

        assertEquals(HttpStatus.NO_CONTENT, contratController.delete(created.idContrat()).getStatusCode());
        assertEquals(HttpStatus.NOT_FOUND, contratController.getById(created.idContrat()).getStatusCode());
    }
}
