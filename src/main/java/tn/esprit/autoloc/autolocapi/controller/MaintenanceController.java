package tn.esprit.autoloc.autolocapi.controller;

import java.util.List;
import java.time.LocalDate;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.autolocapi.domain.Maintenance;
import tn.esprit.autoloc.autolocapi.dto.MaintenanceDTO;
import tn.esprit.autoloc.autolocapi.mapper.MaintenanceMapper;
import tn.esprit.autoloc.autolocapi.service.MaintenanceService;

@RestController
@RequestMapping("/maintenances")
public class MaintenanceController {

    private final MaintenanceService maintenanceService;
    private final MaintenanceMapper maintenanceMapper;

    public MaintenanceController(MaintenanceService maintenanceService, MaintenanceMapper maintenanceMapper) {
        this.maintenanceService = maintenanceService;
        this.maintenanceMapper = maintenanceMapper;
    }

    @GetMapping
    public List<MaintenanceDTO> getAll() {
        return maintenanceService.findAll().stream()
                .map(maintenanceMapper::toDto)
                .toList();
    }

    @GetMapping("/recherche/date-fin-entre")
    public List<MaintenanceDTO> getByDateFinBetween(
            @RequestParam LocalDate debut,
            @RequestParam LocalDate fin) {
        return maintenanceService.findByDateFinBetween(debut, fin).stream()
                .map(maintenanceMapper::toDto).toList();
    }

    @GetMapping("/{id}")
    public ResponseEntity<MaintenanceDTO> getById(@PathVariable Long id) {
        return maintenanceService.findById(id)
                .map(maintenanceMapper::toDto)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping("/add")
    public MaintenanceDTO create(@RequestBody MaintenanceDTO maintenanceDTO) {
        return maintenanceMapper.toDto(maintenanceService.save(
                maintenanceMapper.toEntity(maintenanceDTO), maintenanceDTO.idVehicule()));
    }

    @PutMapping("/{id}")
    public ResponseEntity<MaintenanceDTO> update(
            @PathVariable Long id, @RequestBody MaintenanceDTO maintenanceDTO) {
        if (!maintenanceService.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        Maintenance maintenance = maintenanceMapper.toEntity(maintenanceDTO);
        maintenance.setIdMaintenance(id);
        return ResponseEntity.ok(maintenanceMapper.toDto(maintenanceService.save(
                maintenance, maintenanceDTO.idVehicule())));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        if (!maintenanceService.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        maintenanceService.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
