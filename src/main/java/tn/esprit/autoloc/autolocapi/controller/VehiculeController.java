package tn.esprit.autoloc.autolocapi.controller;

import java.util.List;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.autolocapi.domain.Vehicule;
import tn.esprit.autoloc.autolocapi.dto.VehiculeDTO;
import tn.esprit.autoloc.autolocapi.mapper.VehiculeMapper;
import tn.esprit.autoloc.autolocapi.service.VehiculeService;

@RestController
@RequestMapping("/vehicules")
public class VehiculeController {

    private final VehiculeService vehiculeService;
    private final VehiculeMapper vehiculeMapper;

    public VehiculeController(VehiculeService vehiculeService, VehiculeMapper vehiculeMapper) {
        this.vehiculeService = vehiculeService;
        this.vehiculeMapper = vehiculeMapper;
    }

    @GetMapping
    public List<VehiculeDTO> getAll() {
        return vehiculeService.findAll().stream()
                .map(vehiculeMapper::toDto)
                .toList();
    }

    @GetMapping("/{id}")
    public ResponseEntity<VehiculeDTO> getById(@PathVariable Long id) {
        return vehiculeService.findById(id)
                .map(vehiculeMapper::toDto)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping("/add")
    public VehiculeDTO create(@RequestBody VehiculeDTO vehiculeDTO) {
        return vehiculeMapper.toDto(vehiculeService.save(
                vehiculeMapper.toEntity(vehiculeDTO), vehiculeDTO.idAgence(), vehiculeDTO.idsEquipements()));
    }

    @PutMapping("/{id}")
    public ResponseEntity<VehiculeDTO> update(@PathVariable Long id, @RequestBody VehiculeDTO vehiculeDTO) {
        if (!vehiculeService.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        Vehicule vehicule = vehiculeMapper.toEntity(vehiculeDTO);
        vehicule.setIdVehicule(id);
        return ResponseEntity.ok(vehiculeMapper.toDto(vehiculeService.save(
                vehicule, vehiculeDTO.idAgence(), vehiculeDTO.idsEquipements())));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        if (!vehiculeService.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        vehiculeService.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    @PutMapping("/{id}/agence/{idAgence}")
    public VehiculeDTO affecterAgence(@PathVariable("id") Long idVehicule, @PathVariable Long idAgence) {
        return vehiculeMapper.toDto(vehiculeService.affecterVehicule(idVehicule, idAgence));
    }

    @PutMapping("/{id}/equipements/{idEquipement}")
    public VehiculeDTO affecterEquipement(
            @PathVariable("id") Long idVehicule,
            @PathVariable Long idEquipement) {
        return vehiculeMapper.toDto(vehiculeService.affecterEquipement(idVehicule, idEquipement));
    }

    @DeleteMapping("/{id}/equipements/{idEquipement}")
    public VehiculeDTO desaffecterEquipement(
            @PathVariable("id") Long idVehicule,
            @PathVariable Long idEquipement) {
        return vehiculeMapper.toDto(vehiculeService.desaffecterEquipement(idVehicule, idEquipement));
    }
}
