package tn.esprit.autoloc.autolocapi;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.transaction.annotation.Transactional;
import tn.esprit.autoloc.autolocapi.controller.MaintenanceController;
import tn.esprit.autoloc.autolocapi.domain.Vehicule;
import tn.esprit.autoloc.autolocapi.dto.MaintenanceDTO;
import tn.esprit.autoloc.autolocapi.repository.VehiculeRepository;

import java.math.BigDecimal;
import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@Transactional
class MaintenanceControllerTest {

    @Autowired
    private MaintenanceController maintenanceController;

    @Autowired
    private VehiculeRepository vehiculeRepository;

    @Test
    void crudOperationsMapVehicleRelationToItsId() {
        Vehicule vehicule = new Vehicule();
        vehicule.setImmatriculation("TEST-MAINTENANCE");
        vehicule.setMarque("Test");
        vehicule.setModele("Model");
        vehicule.setTarifJournalier(new BigDecimal("100.00"));
        vehicule = vehiculeRepository.save(vehicule);

        MaintenanceDTO created = maintenanceController.create(new MaintenanceDTO(
                null,
                LocalDate.of(2026, 1, 15),
                LocalDate.of(2026, 1, 16),
                "Révision",
                vehicule.getIdVehicule()));

        assertNotNull(created.idMaintenance());
        assertEquals(vehicule.getIdVehicule(), created.idVehicule());
        assertTrue(maintenanceController.getAll().contains(created));
        assertEquals(created, maintenanceController.getById(created.idMaintenance()).getBody());

        ResponseEntity<MaintenanceDTO> updatedResponse = maintenanceController.update(
                created.idMaintenance(),
                new MaintenanceDTO(
                        null,
                        LocalDate.of(2026, 1, 17),
                        LocalDate.of(2026, 1, 18),
                        "Révision terminée",
                        vehicule.getIdVehicule()));

        assertEquals(HttpStatus.OK, updatedResponse.getStatusCode());
        assertNotNull(updatedResponse.getBody());
        assertEquals(created.idMaintenance(), updatedResponse.getBody().idMaintenance());
        assertEquals(vehicule.getIdVehicule(), updatedResponse.getBody().idVehicule());
        assertEquals("Révision terminée", updatedResponse.getBody().description());

        assertEquals(HttpStatus.NO_CONTENT,
                maintenanceController.delete(created.idMaintenance()).getStatusCode());
        assertEquals(HttpStatus.NOT_FOUND,
                maintenanceController.getById(created.idMaintenance()).getStatusCode());
    }
}
