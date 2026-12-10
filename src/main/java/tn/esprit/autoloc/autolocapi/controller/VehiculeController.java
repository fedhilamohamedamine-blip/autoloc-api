package tn.esprit.autoloc.autolocapi.controller;

import java.util.List;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.autolocapi.domain.CategorieVehicule;
import tn.esprit.autoloc.autolocapi.domain.Vehicule;
import tn.esprit.autoloc.autolocapi.dto.VehiculeDTO;
import tn.esprit.autoloc.autolocapi.mapper.VehiculeMapper;
import tn.esprit.autoloc.autolocapi.service.AffectationService;
import tn.esprit.autoloc.autolocapi.service.VehiculeService;

@RestController
@RequestMapping("/vehicules")
public class VehiculeController {

    private final VehiculeService vehiculeService;
    private final AffectationService affectationService;
    private final VehiculeMapper vehiculeMapper;

    public VehiculeController(
            VehiculeService vehiculeService,
            AffectationService affectationService,
            VehiculeMapper vehiculeMapper) {
        this.vehiculeService = vehiculeService;
        this.affectationService = affectationService;
        this.vehiculeMapper = vehiculeMapper;
    }

    @GetMapping
    public List<VehiculeDTO> getAll() {
        return vehiculeService.findAll().stream()
                .map(vehiculeMapper::toDto)
                .toList();
    }

    @GetMapping("/recherche/par-marque")
    public List<VehiculeDTO> getByMarque(@RequestParam String marque) {
        return vehiculeService.findByMarque(marque).stream().map(vehiculeMapper::toDto).toList();
    }

    @GetMapping("/recherche/par-agence/{idAgence}")
    public List<VehiculeDTO> getByAgence(@PathVariable Long idAgence) {
        return vehiculeService.findByAgenceId(idAgence).stream().map(vehiculeMapper::toDto).toList();
    }

    @GetMapping("/statistiques/par-agence")
    public List<Object[]> compterVehiculesParAgence() {
        return vehiculeService.compterVehiculesParAgence();
    }

    @GetMapping("/recherche/par-categorie")
    public List<VehiculeDTO> getByCategorie(@RequestParam CategorieVehicule categorie) {
        return vehiculeService.findByCategorie(categorie).stream().map(vehiculeMapper::toDto).toList();
    }

    @GetMapping("/disponibles")
    public List<VehiculeDTO> getDisponibles() {
        return vehiculeService.findDisponibles().stream().map(vehiculeMapper::toDto).toList();
    }

    @GetMapping("/recherche/marque-contient")
    public List<VehiculeDTO> getByMarqueContaining(@RequestParam String chaine) {
        return vehiculeService.findByMarqueContaining(chaine).stream().map(vehiculeMapper::toDto).toList();
    }

    @GetMapping("/recherche/modele-commence-par")
    public List<VehiculeDTO> getByModeleStartingWith(@RequestParam String chaine) {
        return vehiculeService.findByModeleStartingWith(chaine).stream().map(vehiculeMapper::toDto).toList();
    }

    @GetMapping("/recherche/tarif-superieur-a-100")
    public List<VehiculeDTO> getTarifSuperieurA100() {
        return vehiculeService.findTarifSuperieurA100().stream().map(vehiculeMapper::toDto).toList();
    }

    @GetMapping("/recherche/tarif-inferieur-a-50")
    public List<VehiculeDTO> getTarifInferieurA50() {
        return vehiculeService.findTarifInferieurA50().stream().map(vehiculeMapper::toDto).toList();
    }

    @GetMapping("/recherche/tarif-superieur-ou-egal-a-80")
    public List<VehiculeDTO> getTarifSuperieurOuEgalA80() {
        return vehiculeService.findTarifSuperieurOuEgalA80().stream().map(vehiculeMapper::toDto).toList();
    }

    @GetMapping("/recherche/par-marque-disponible")
    public List<VehiculeDTO> getDisponiblesByMarque(@RequestParam String marque) {
        return vehiculeService.findDisponiblesByMarque(marque).stream().map(vehiculeMapper::toDto).toList();
    }

    @GetMapping("/recherche/categories-suv-berline")
    public List<VehiculeDTO> getByCategorieSuvOuBerline() {
        return vehiculeService.findByCategorieSuvOuBerline().stream().map(vehiculeMapper::toDto).toList();
    }

    @GetMapping("/recherche/par-marque-tarif-inferieur-a-100")
    public List<VehiculeDTO> getByMarqueAvecTarifInferieurA100(@RequestParam String marque) {
        return vehiculeService.findByMarqueAvecTarifInferieurA100(marque).stream()
                .map(vehiculeMapper::toDto).toList();
    }

    @GetMapping("/disponibles/tri-tarif-croissant")
    public List<VehiculeDTO> getDisponiblesTriesParTarifCroissant() {
        return vehiculeService.findDisponiblesTriesParTarifCroissant().stream()
                .map(vehiculeMapper::toDto).toList();
    }

    @GetMapping("/tri-tarif-decroissant")
    public List<VehiculeDTO> getTriesParTarifDecroissant() {
        return vehiculeService.findTriesParTarifDecroissant().stream()
                .map(vehiculeMapper::toDto).toList();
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
        return vehiculeMapper.toDto(affectationService.affecterVehicule(idVehicule, idAgence));
    }

    @PutMapping("/{id}/equipements/{idEquipement}")
    public VehiculeDTO affecterEquipement(
            @PathVariable("id") Long idVehicule,
            @PathVariable Long idEquipement) {
        return vehiculeMapper.toDto(affectationService.affecterEquipement(idVehicule, idEquipement));
    }

    @DeleteMapping("/{id}/equipements/{idEquipement}")
    public VehiculeDTO desaffecterEquipement(
            @PathVariable("id") Long idVehicule,
            @PathVariable Long idEquipement) {
        return vehiculeMapper.toDto(affectationService.desaffecterEquipement(idVehicule, idEquipement));
    }
}
