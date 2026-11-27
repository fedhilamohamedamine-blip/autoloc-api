package tn.esprit.autoloc.autolocapi;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.transaction.annotation.Transactional;
import tn.esprit.autoloc.autolocapi.controller.AgenceController;
import tn.esprit.autoloc.autolocapi.dto.AgenceDTO;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@Transactional
class AgenceControllerTest {

    @Autowired
    private AgenceController agenceController;

    @Test
    void crudOperationsUseAgenceDto() {
        AgenceDTO created = agenceController.create(
                new AgenceDTO(null, "Agence Test", "Tunis", "Centre Ville", "71123456"));

        assertNotNull(created.idAgence());
        assertEquals("Agence Test", created.nom());
        assertTrue(agenceController.getAll().contains(created));
        assertEquals(created, agenceController.getById(created.idAgence()).getBody());

        ResponseEntity<AgenceDTO> updatedResponse = agenceController.update(
                created.idAgence(),
                new AgenceDTO(null, "Agence Modifiee", "Sfax", "Avenue Habib Bourguiba", "74234567"));

        assertEquals(HttpStatus.OK, updatedResponse.getStatusCode());
        assertNotNull(updatedResponse.getBody());
        assertEquals(created.idAgence(), updatedResponse.getBody().idAgence());
        assertEquals("Agence Modifiee", updatedResponse.getBody().nom());

        assertEquals(HttpStatus.NO_CONTENT, agenceController.delete(created.idAgence()).getStatusCode());
        assertEquals(HttpStatus.NOT_FOUND, agenceController.getById(created.idAgence()).getStatusCode());
    }
}
