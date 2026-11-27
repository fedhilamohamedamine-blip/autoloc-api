package tn.esprit.autoloc.autolocapi;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.transaction.annotation.Transactional;
import tn.esprit.autoloc.autolocapi.controller.ClientController;
import tn.esprit.autoloc.autolocapi.dto.ClientDTO;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@Transactional
class ClientControllerTest {

    @Autowired
    private ClientController clientController;

    @Test
    void crudOperationsUseClientDto() {
        ClientDTO created = clientController.create(new ClientDTO(
                null,
                "Test",
                "Client",
                "client.test@example.com",
                "71123456",
                "PERMIS-TEST",
                LocalDate.of(2026, 1, 15)));

        assertNotNull(created.idClient());
        assertEquals("client.test@example.com", created.email());
        assertTrue(clientController.getAll().contains(created));
        assertEquals(created, clientController.getById(created.idClient()).getBody());

        ResponseEntity<ClientDTO> updatedResponse = clientController.update(
                created.idClient(),
                new ClientDTO(
                        null,
                        "Client Modifie",
                        "Test",
                        "client.updated@example.com",
                        "74234567",
                        "PERMIS-UPDATED",
                        LocalDate.of(2026, 2, 20)));

        assertEquals(HttpStatus.OK, updatedResponse.getStatusCode());
        assertNotNull(updatedResponse.getBody());
        assertEquals(created.idClient(), updatedResponse.getBody().idClient());
        assertEquals("client.updated@example.com", updatedResponse.getBody().email());

        assertEquals(HttpStatus.NO_CONTENT, clientController.delete(created.idClient()).getStatusCode());
        assertEquals(HttpStatus.NOT_FOUND, clientController.getById(created.idClient()).getStatusCode());
    }
}
