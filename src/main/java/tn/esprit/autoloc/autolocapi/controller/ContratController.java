package tn.esprit.autoloc.autolocapi.controller;

import java.util.List;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.autolocapi.domain.Contrat;
import tn.esprit.autoloc.autolocapi.dto.ContratDTO;
import tn.esprit.autoloc.autolocapi.mapper.ContratMapper;
import tn.esprit.autoloc.autolocapi.service.ContratService;

@RestController
@RequestMapping("/contrats")
public class ContratController {

    private final ContratService contratService;
    private final ContratMapper contratMapper;

    public ContratController(ContratService contratService, ContratMapper contratMapper) {
        this.contratService = contratService;
        this.contratMapper = contratMapper;
    }

    @GetMapping
    public List<ContratDTO> getAll() {
        return contratService.findAll().stream()
                .map(contratMapper::toDto)
                .toList();
    }

    @GetMapping("/{id}")
    public ResponseEntity<ContratDTO> getById(@PathVariable Long id) {
        return contratService.findById(id)
                .map(contratMapper::toDto)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping("/add")
    public ContratDTO create(@RequestBody ContratDTO contratDTO) {
        return contratMapper.toDto(contratService.save(contratMapper.toEntity(contratDTO)));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ContratDTO> update(@PathVariable Long id, @RequestBody ContratDTO contratDTO) {
        if (!contratService.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        Contrat contrat = contratMapper.toEntity(contratDTO);
        contrat.setIdContrat(id);
        return ResponseEntity.ok(contratMapper.toDto(contratService.save(contrat)));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        if (!contratService.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        contratService.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
