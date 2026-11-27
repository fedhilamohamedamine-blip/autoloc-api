package tn.esprit.autoloc.autolocapi.controller;

import java.util.List;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.autolocapi.domain.Paiement;
import tn.esprit.autoloc.autolocapi.dto.PaiementDTO;
import tn.esprit.autoloc.autolocapi.mapper.PaiementMapper;
import tn.esprit.autoloc.autolocapi.service.PaiementService;

@RestController
@RequestMapping("/paiements")
public class PaiementController {

    private final PaiementService paiementService;
    private final PaiementMapper paiementMapper;

    public PaiementController(PaiementService paiementService, PaiementMapper paiementMapper) {
        this.paiementService = paiementService;
        this.paiementMapper = paiementMapper;
    }

    @GetMapping
    public List<PaiementDTO> getAll() {
        return paiementService.findAll().stream()
                .map(paiementMapper::toDto)
                .toList();
    }

    @GetMapping("/{id}")
    public ResponseEntity<PaiementDTO> getById(@PathVariable Long id) {
        return paiementService.findById(id)
                .map(paiementMapper::toDto)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping("/add")
    public PaiementDTO create(@RequestBody PaiementDTO paiementDTO) {
        return paiementMapper.toDto(paiementService.save(
                paiementMapper.toEntity(paiementDTO), paiementDTO.idContrat()));
    }

    @PutMapping("/{id}")
    public ResponseEntity<PaiementDTO> update(@PathVariable Long id, @RequestBody PaiementDTO paiementDTO) {
        if (!paiementService.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        Paiement paiement = paiementMapper.toEntity(paiementDTO);
        paiement.setIdPaiement(id);
        return ResponseEntity.ok(paiementMapper.toDto(paiementService.save(
                paiement, paiementDTO.idContrat())));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        if (!paiementService.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        paiementService.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
