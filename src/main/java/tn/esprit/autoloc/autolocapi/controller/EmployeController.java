package tn.esprit.autoloc.autolocapi.controller;

import java.util.List;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.autolocapi.domain.Employe;
import tn.esprit.autoloc.autolocapi.dto.EmployeDTO;
import tn.esprit.autoloc.autolocapi.mapper.EmployeMapper;
import tn.esprit.autoloc.autolocapi.service.AffectationService;
import tn.esprit.autoloc.autolocapi.service.EmployeService;

@RestController
@RequestMapping("/employes")
public class EmployeController {

    private final EmployeService employeService;
    private final AffectationService affectationService;
    private final EmployeMapper employeMapper;

    public EmployeController(
            EmployeService employeService,
            AffectationService affectationService,
            EmployeMapper employeMapper) {
        this.employeService = employeService;
        this.affectationService = affectationService;
        this.employeMapper = employeMapper;
    }

    @GetMapping
    public List<EmployeDTO> getAll() {
        return employeService.findAll().stream()
                .map(employeMapper::toDto)
                .toList();
    }

    @GetMapping("/{id}")
    public ResponseEntity<EmployeDTO> getById(@PathVariable Long id) {
        return employeService.findById(id)
                .map(employeMapper::toDto)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping("/add")
    public EmployeDTO create(@RequestBody EmployeDTO employeDTO) {
        return employeMapper.toDto(employeService.save(employeMapper.toEntity(employeDTO)));
    }

    @PutMapping("/{id}")
    public ResponseEntity<EmployeDTO> update(@PathVariable Long id, @RequestBody EmployeDTO employeDTO) {
        if (!employeService.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        Employe employe = employeMapper.toEntity(employeDTO);
        employe.setIdEmploye(id);
        return ResponseEntity.ok(employeMapper.toDto(employeService.save(employe)));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        if (!employeService.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        employeService.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    @PutMapping("/{id}/desaffecter")
    public EmployeDTO desaffecter(@PathVariable("id") Long idEmploye) {
        return employeMapper.toDto(affectationService.desaffecterEmploye(idEmploye));
    }

    @PutMapping("/{id}/affecter/{idAgence}")
    public EmployeDTO affecter(
            @PathVariable("id") Long idEmploye,
            @PathVariable Long idAgence) {
        return employeMapper.toDto(affectationService.affecterEmploye(idEmploye, idAgence));
    }
}
