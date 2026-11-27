package tn.esprit.autoloc.autolocapi;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.transaction.annotation.Transactional;
import tn.esprit.autoloc.autolocapi.controller.VehiculeController;
import tn.esprit.autoloc.autolocapi.domain.Agence;
import tn.esprit.autoloc.autolocapi.domain.CategorieVehicule;
import tn.esprit.autoloc.autolocapi.domain.Equipement;
import tn.esprit.autoloc.autolocapi.domain.StatutVehicule;
import tn.esprit.autoloc.autolocapi.dto.VehiculeDTO;
import tn.esprit.autoloc.autolocapi.repository.AgenceRepository;
import tn.esprit.autoloc.autolocapi.repository.EquipementRepository;

import java.math.BigDecimal;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@Transactional
class VehiculeControllerTest {

    @Autowired
    private VehiculeController vehiculeController;

    @Autowired
    private AgenceRepository agenceRepository;

    @Autowired
    private EquipementRepository equipementRepository;

    @Test
    void crudAndAssociationOperationsUseVehiculeDto() {
        Agence agence = new Agence();
        agence.setNom("Agence Vehicule Test");
        agence.setVille("Tunis");
        agence.setAdresse("Centre Ville");
        agence = agenceRepository.save(agence);

        Equipement equipement = new Equipement();
        equipement.setLibelle("GPS Test");
        equipement = equipementRepository.save(equipement);

        VehiculeDTO created = vehiculeController.create(new VehiculeDTO(
                null,
                "DTO-TEST-VEHICLE",
                "Test",
                "Model",
                CategorieVehicule.BERLINE,
                new BigDecimal("125.50"),
                StatutVehicule.DISPONIBLE,
                agence.getIdAgence(),
                List.of(equipement.getIdEquipement())));

        assertNotNull(created.idVehicule());
        assertEquals(agence.getIdAgence(), created.idAgence());
        assertEquals(List.of(equipement.getIdEquipement()), created.idsEquipements());
        assertTrue(vehiculeController.getAll().contains(created));
        assertEquals(created, vehiculeController.getById(created.idVehicule()).getBody());

        ResponseEntity<VehiculeDTO> updatedResponse = vehiculeController.update(
                created.idVehicule(),
                new VehiculeDTO(
                        null,
                        "DTO-TEST-VEHICLE",
                        "Test Modifie",
                        "Model",
                        CategorieVehicule.SUV,
                        new BigDecimal("150.00"),
                        StatutVehicule.DISPONIBLE,
                        agence.getIdAgence(),
                        List.of(equipement.getIdEquipement())));

        assertEquals(HttpStatus.OK, updatedResponse.getStatusCode());
        assertNotNull(updatedResponse.getBody());
        assertEquals(created.idVehicule(), updatedResponse.getBody().idVehicule());
        assertEquals(new BigDecimal("150.00"), updatedResponse.getBody().tarifJournalier());
        assertEquals(agence.getIdAgence(), updatedResponse.getBody().idAgence());

        VehiculeDTO affectedEquipment = vehiculeController.affecterEquipement(
                created.idVehicule(), equipement.getIdEquipement());
        assertEquals(List.of(equipement.getIdEquipement()), affectedEquipment.idsEquipements());
        VehiculeDTO removedEquipment = vehiculeController.desaffecterEquipement(
                created.idVehicule(), equipement.getIdEquipement());
        assertTrue(removedEquipment.idsEquipements().isEmpty());
        assertEquals(agence.getIdAgence(),
                vehiculeController.affecterAgence(created.idVehicule(), agence.getIdAgence()).idAgence());

        assertEquals(HttpStatus.NO_CONTENT, vehiculeController.delete(created.idVehicule()).getStatusCode());
        assertEquals(HttpStatus.NOT_FOUND, vehiculeController.getById(created.idVehicule()).getStatusCode());
    }
}
