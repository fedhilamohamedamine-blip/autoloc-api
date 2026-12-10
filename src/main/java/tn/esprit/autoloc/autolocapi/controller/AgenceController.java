package tn.esprit.autoloc.autolocapi.controller;

import java.util.List;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.autolocapi.domain.Agence;
import tn.esprit.autoloc.autolocapi.dto.AgenceDTO;
import tn.esprit.autoloc.autolocapi.mapper.AgenceMapper;
import tn.esprit.autoloc.autolocapi.service.AgenceService;

@RestController
@RequestMapping("/agences")
public class AgenceController {

    private final AgenceService agenceService;
    private final AgenceMapper agenceMapper;

    public AgenceController(AgenceService agenceService, AgenceMapper agenceMapper) {
        this.agenceService = agenceService;
        this.agenceMapper = agenceMapper;
    }

    @GetMapping
    public List<AgenceDTO> getAll() {
        return agenceService.findAll().stream()
                .map(agenceMapper::toDto)
                .toList();
    }

    @GetMapping("/recherche/par-ville")
    public List<AgenceDTO> getByVille(@RequestParam String ville) {
        return agenceService.findByVille(ville).stream().map(agenceMapper::toDto).toList();
    }

    @GetMapping("/recherche/nom-se-termine-par")
    public List<AgenceDTO> getByNomEndingWith(@RequestParam String suffixe) {
        return agenceService.findByNomEndingWith(suffixe).stream().map(agenceMapper::toDto).toList();
    }

    @GetMapping("/{id}")
    public ResponseEntity<AgenceDTO> getById(@PathVariable Long id) {
        return agenceService.findById(id)
                .map(agenceMapper::toDto)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping("/add")
    public AgenceDTO create(@RequestBody AgenceDTO agenceDTO) {
        return agenceMapper.toDto(agenceService.save(agenceMapper.toEntity(agenceDTO)));
    }

    @PutMapping("/{id}")
    public ResponseEntity<AgenceDTO> update(@PathVariable Long id, @RequestBody AgenceDTO agenceDTO) {
        if (!agenceService.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        Agence agence = agenceMapper.toEntity(agenceDTO);
        agence.setIdAgence(id);
        return ResponseEntity.ok(agenceMapper.toDto(agenceService.save(agence)));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        if (!agenceService.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        agenceService.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
