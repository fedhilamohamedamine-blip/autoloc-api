package tn.esprit.autoloc.autolocapi.service;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;
import tn.esprit.autoloc.autolocapi.domain.Reservation;
import tn.esprit.autoloc.autolocapi.repository.ClientRepository;
import tn.esprit.autoloc.autolocapi.repository.ContratRepository;
import tn.esprit.autoloc.autolocapi.repository.ReservationRepository;
import tn.esprit.autoloc.autolocapi.repository.VehiculeRepository;

import java.util.List;
import java.util.Optional;

@Service
public class ReservationService {

    private final ReservationRepository reservationRepository;
    private final ClientRepository clientRepository;
    private final VehiculeRepository vehiculeRepository;
    private final ContratRepository contratRepository;

    public ReservationService(
            ReservationRepository reservationRepository,
            ClientRepository clientRepository,
            VehiculeRepository vehiculeRepository,
            ContratRepository contratRepository) {
        this.reservationRepository = reservationRepository;
        this.clientRepository = clientRepository;
        this.vehiculeRepository = vehiculeRepository;
        this.contratRepository = contratRepository;
    }

    public List<Reservation> findAll() {
        return reservationRepository.findAll();
    }

    public Optional<Reservation> findById(Long id) {
        return reservationRepository.findById(id);
    }

    public Reservation save(Reservation reservation) {
        return reservationRepository.save(reservation);
    }

    @Transactional
    public Reservation save(Reservation reservation, Long idClient, Long idVehicule, Long idContrat) {
        reservation.setClient(idClient == null
                ? null
                : clientRepository.findById(idClient)
                        .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Client introuvable")));
        reservation.setVehicule(idVehicule == null
                ? null
                : vehiculeRepository.findById(idVehicule)
                        .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Véhicule introuvable")));
        reservation.setContrat(idContrat == null
                ? null
                : contratRepository.findById(idContrat)
                        .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Contrat introuvable")));
        return reservationRepository.save(reservation);
    }

    public void deleteById(Long id) {
        reservationRepository.deleteById(id);
    }

    public boolean existsById(Long id) {
        return reservationRepository.existsById(id);
    }
}
