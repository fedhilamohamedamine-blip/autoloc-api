package tn.esprit.autoloc.autolocapi.controller;

import java.util.List;
import java.time.LocalDate;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.autolocapi.domain.Reservation;
import tn.esprit.autoloc.autolocapi.dto.ReservationDTO;
import tn.esprit.autoloc.autolocapi.mapper.ReservationMapper;
import tn.esprit.autoloc.autolocapi.service.ReservationService;

@RestController
@RequestMapping("/reservations")
public class ReservationController {

    private final ReservationService reservationService;
    private final ReservationMapper reservationMapper;

    public ReservationController(ReservationService reservationService, ReservationMapper reservationMapper) {
        this.reservationService = reservationService;
        this.reservationMapper = reservationMapper;
    }

    @GetMapping
    public List<ReservationDTO> getAll() {
        return reservationService.findAll().stream()
                .map(reservationMapper::toDto)
                .toList();
    }

    @GetMapping("/recherche/debut-apres")
    public List<ReservationDTO> getByDateDebutAfter(@RequestParam LocalDate date) {
        return reservationService.findByDateDebutAfter(date).stream()
                .map(reservationMapper::toDto).toList();
    }

    @GetMapping("/recherche/fin-avant")
    public List<ReservationDTO> getByDateFinBefore(@RequestParam LocalDate date) {
        return reservationService.findByDateFinBefore(date).stream()
                .map(reservationMapper::toDto).toList();
    }

    @GetMapping("/recherche/par-client/{idClient}")
    public List<ReservationDTO> getByClient(@PathVariable Long idClient) {
        return reservationService.findByClientId(idClient).stream()
                .map(reservationMapper::toDto).toList();
    }

    @GetMapping("/statistiques/par-client")
    public List<Object[]> compterReservationsParClient() {
        return reservationService.compterReservationsParClient();
    }

    @GetMapping("/{id}")
    public ResponseEntity<ReservationDTO> getById(@PathVariable Long id) {
        return reservationService.findById(id)
                .map(reservationMapper::toDto)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping("/add")
    public ReservationDTO create(@RequestBody ReservationDTO reservationDTO) {
        return reservationMapper.toDto(reservationService.save(
                reservationMapper.toEntity(reservationDTO),
                reservationDTO.idClient(),
                reservationDTO.idVehicule(),
                reservationDTO.idContrat()));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ReservationDTO> update(
            @PathVariable Long id, @RequestBody ReservationDTO reservationDTO) {
        if (!reservationService.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        Reservation reservation = reservationMapper.toEntity(reservationDTO);
        reservation.setIdReservation(id);
        return ResponseEntity.ok(reservationMapper.toDto(reservationService.save(
                reservation,
                reservationDTO.idClient(),
                reservationDTO.idVehicule(),
                reservationDTO.idContrat())));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        if (!reservationService.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        reservationService.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
