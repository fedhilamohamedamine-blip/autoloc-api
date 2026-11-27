package tn.esprit.autoloc.autolocapi;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.transaction.annotation.Transactional;
import tn.esprit.autoloc.autolocapi.controller.EmployeController;
import tn.esprit.autoloc.autolocapi.domain.Agence;
import tn.esprit.autoloc.autolocapi.domain.RoleEmploye;
import tn.esprit.autoloc.autolocapi.dto.AgenceDTO;
import tn.esprit.autoloc.autolocapi.dto.EmployeDTO;
import tn.esprit.autoloc.autolocapi.service.AgenceService;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@Transactional
class EmployeControllerTest {

    @Autowired
    private EmployeController employeController;

    @Autowired
    private AgenceService agenceService;

    @Test
    void crudAndAgenceOperationsUseEmployeDto() {
        Agence agence = new Agence();
        agence.setNom("Agence Employe Test");
        agence.setVille("Tunis");
        agence.setAdresse("Centre Ville");
        agence.setTelephone("71123456");
        agence = agenceService.save(agence);

        AgenceDTO agenceDTO = new AgenceDTO(
                agence.getIdAgence(),
                agence.getNom(),
                agence.getVille(),
                agence.getAdresse(),
                agence.getTelephone());
        EmployeDTO created = employeController.create(
                new EmployeDTO(null, "Nom", "Prenom", RoleEmploye.AGENT, agenceDTO));

        assertNotNull(created.idEmploye());
        assertEquals(agence.getIdAgence(), created.agence().idAgence());
        assertTrue(employeController.getAll().contains(created));
        assertEquals(created, employeController.getById(created.idEmploye()).getBody());

        ResponseEntity<EmployeDTO> updatedResponse = employeController.update(
                created.idEmploye(),
                new EmployeDTO(null, "Nom Modifie", "Prenom", RoleEmploye.MANAGER, agenceDTO));

        assertEquals(HttpStatus.OK, updatedResponse.getStatusCode());
        assertNotNull(updatedResponse.getBody());
        assertEquals(created.idEmploye(), updatedResponse.getBody().idEmploye());
        assertEquals("Nom Modifie", updatedResponse.getBody().nom());
        assertEquals(agence.getIdAgence(), updatedResponse.getBody().agence().idAgence());

        EmployeDTO desaffecte = employeController.desaffecter(created.idEmploye());
        assertNull(desaffecte.agence());

        EmployeDTO affecte = employeController.affecter(created.idEmploye(), agence.getIdAgence());
        assertEquals(agence.getIdAgence(), affecte.agence().idAgence());

        assertEquals(HttpStatus.NO_CONTENT, employeController.delete(created.idEmploye()).getStatusCode());
        assertEquals(HttpStatus.NOT_FOUND, employeController.getById(created.idEmploye()).getStatusCode());
    }
}
