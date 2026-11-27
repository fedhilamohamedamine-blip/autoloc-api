package tn.esprit.autoloc.autolocapi.controller;

import java.util.List;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.autolocapi.domain.Equipement;
import tn.esprit.autoloc.autolocapi.dto.EquipementDTO;
import tn.esprit.autoloc.autolocapi.mapper.EquipementMapper;
import tn.esprit.autoloc.autolocapi.service.EquipementService;

@RestController
@RequestMapping("/equipements")
public class EquipementController {

    private final EquipementService equipementService;
    private final EquipementMapper equipementMapper;

    public EquipementController(EquipementService equipementService, EquipementMapper equipementMapper) {
        this.equipementService = equipementService;
        this.equipementMapper = equipementMapper;
    }

    @GetMapping
    public List<EquipementDTO> getAll() {
        return equipementService.findAll().stream()
                .map(equipementMapper::toDto)
                .toList();
    }

    @GetMapping("/{id}")
    public ResponseEntity<EquipementDTO> getById(@PathVariable Long id) {
        return equipementService.findById(id)
                .map(equipementMapper::toDto)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping("/add")
    public EquipementDTO create(@RequestBody EquipementDTO equipementDTO) {
        return equipementMapper.toDto(equipementService.save(equipementMapper.toEntity(equipementDTO)));
    }

    @PutMapping("/{id}")
    public ResponseEntity<EquipementDTO> update(@PathVariable Long id, @RequestBody EquipementDTO equipementDTO) {
        if (!equipementService.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        Equipement equipement = equipementMapper.toEntity(equipementDTO);
        equipement.setIdEquipement(id);
        return ResponseEntity.ok(equipementMapper.toDto(equipementService.save(equipement)));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        if (!equipementService.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        equipementService.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
