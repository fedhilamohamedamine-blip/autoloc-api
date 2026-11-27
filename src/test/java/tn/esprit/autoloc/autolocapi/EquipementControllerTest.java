package tn.esprit.autoloc.autolocapi;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.transaction.annotation.Transactional;
import tn.esprit.autoloc.autolocapi.controller.EquipementController;
import tn.esprit.autoloc.autolocapi.dto.EquipementDTO;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@Transactional
class EquipementControllerTest {

    @Autowired
    private EquipementController equipementController;

    @Test
    void crudOperationsUseEquipementDto() {
        EquipementDTO created = equipementController.create(new EquipementDTO(null, "GPS"));

        assertNotNull(created.idEquipement());
        assertEquals("GPS", created.libelle());
        assertTrue(equipementController.getAll().contains(created));
        assertEquals(created, equipementController.getById(created.idEquipement()).getBody());

        ResponseEntity<EquipementDTO> updatedResponse = equipementController.update(
                created.idEquipement(),
                new EquipementDTO(null, "Siege enfant"));

        assertEquals(HttpStatus.OK, updatedResponse.getStatusCode());
        assertNotNull(updatedResponse.getBody());
        assertEquals(created.idEquipement(), updatedResponse.getBody().idEquipement());
        assertEquals("Siege enfant", updatedResponse.getBody().libelle());

        assertEquals(HttpStatus.NO_CONTENT,
                equipementController.delete(created.idEquipement()).getStatusCode());
        assertEquals(HttpStatus.NOT_FOUND,
                equipementController.getById(created.idEquipement()).getStatusCode());
    }
}
