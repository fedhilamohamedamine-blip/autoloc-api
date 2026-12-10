package tn.esprit.autoloc.autolocapi;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.transaction.annotation.Transactional;
import tn.esprit.autoloc.autolocapi.controller.ReservationController;
import tn.esprit.autoloc.autolocapi.domain.*;
import tn.esprit.autoloc.autolocapi.dto.ReservationDTO;
import tn.esprit.autoloc.autolocapi.repository.ClientRepository;
import tn.esprit.autoloc.autolocapi.repository.ContratRepository;
import tn.esprit.autoloc.autolocapi.repository.VehiculeRepository;

import java.math.BigDecimal;
import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@Transactional
class ReservationControllerTest {

    @Autowired
    private ReservationController reservationController;

    @Autowired
    private ClientRepository clientRepository;

    @Autowired
    private VehiculeRepository vehiculeRepository;

    @Autowired
    private ContratRepository contratRepository;

    @Test
    void crudOperationsMapReservationRelationshipsToIds() {
        Client client = new Client();
        client.setNom("Client");
        client.setPrenom("Test");
        client.setEmail("reservation.test@example.com");
        client.setTelephone("71123456");
        client = clientRepository.save(client);

        Vehicule vehicule = new Vehicule();
        vehicule.setImmatriculation("TEST-RESERVATION");
        vehicule.setMarque("Test");
        vehicule.setModele("Model");
        vehicule.setTarifJournalier(new BigDecimal("100.00"));
        vehicule = vehiculeRepository.save(vehicule);

        Contrat contrat = new Contrat();
        contrat.setDateSignature(LocalDate.of(2026, 1, 10));
        contrat.setMontantTotal(new BigDecimal("500.00"));
        contrat = contratRepository.save(contrat);

        ReservationDTO created = reservationController.create(new ReservationDTO(
                null,
                LocalDate.of(2026, 2, 1),
                LocalDate.of(2026, 2, 5),
                StatutReservation.CONFIRMEE,
                client.getIdClient(),
                vehicule.getIdVehicule(),
                contrat.getIdContrat()));

        assertNotNull(created.idReservation());
        assertEquals(client.getIdClient(), created.idClient());
        assertEquals(vehicule.getIdVehicule(), created.idVehicule());
        assertEquals(contrat.getIdContrat(), created.idContrat());
        assertTrue(reservationController.getAll().contains(created));
        assertEquals(created, reservationController.getById(created.idReservation()).getBody());

        ResponseEntity<ReservationDTO> updatedResponse = reservationController.update(
                created.idReservation(),
                new ReservationDTO(
                        null,
                        LocalDate.of(2026, 2, 2),
                        LocalDate.of(2026, 2, 6),
                        StatutReservation.TERMINEE,
                        client.getIdClient(),
                        vehicule.getIdVehicule(),
                        contrat.getIdContrat()));

        assertEquals(HttpStatus.OK, updatedResponse.getStatusCode());
        assertNotNull(updatedResponse.getBody());
        assertEquals(created.idReservation(), updatedResponse.getBody().idReservation());
        assertEquals(StatutReservation.TERMINEE, updatedResponse.getBody().statut());
        assertEquals(client.getIdClient(), updatedResponse.getBody().idClient());
        assertEquals(vehicule.getIdVehicule(), updatedResponse.getBody().idVehicule());
        assertEquals(contrat.getIdContrat(), updatedResponse.getBody().idContrat());

        assertEquals(HttpStatus.NO_CONTENT,
                reservationController.delete(created.idReservation()).getStatusCode());
        assertEquals(HttpStatus.NOT_FOUND,
                reservationController.getById(created.idReservation()).getStatusCode());
    }

    @Test
    void rechercheEtComptageParClientUtilisentLesAssociations() {
        Client client = new Client();
        client.setNom("Client");
        client.setPrenom("Recherche");
        client.setEmail("client.search@example.com");
        client = clientRepository.save(client);
        Long idClient = client.getIdClient();

        ReservationDTO created = reservationController.create(new ReservationDTO(
                null,
                LocalDate.of(2026, 3, 1),
                LocalDate.of(2026, 3, 5),
                StatutReservation.CONFIRMEE,
                idClient,
                null,
                null));

        var resultats = reservationController.getByClient(idClient);
        assertEquals(1, resultats.size());
        assertEquals(created.idReservation(), resultats.get(0).idReservation());

        Object[] statistique = reservationController.compterReservationsParClient().stream()
                .filter(row -> ((Client) row[0]).getIdClient().equals(idClient))
                .findFirst()
                .orElseThrow();
        assertEquals(1L, statistique[1]);
    }

    @Test
    void rechercheReservationsParClientInexistantRetourne404() {
        assertThrows(org.springframework.web.server.ResponseStatusException.class,
                () -> reservationController.getByClient(Long.MAX_VALUE));
    }
}
