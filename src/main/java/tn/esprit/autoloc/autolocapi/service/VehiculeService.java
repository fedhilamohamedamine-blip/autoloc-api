package tn.esprit.autoloc.autolocapi.service;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;
import tn.esprit.autoloc.autolocapi.domain.Agence;
import tn.esprit.autoloc.autolocapi.domain.CategorieVehicule;
import tn.esprit.autoloc.autolocapi.domain.Equipement;
import tn.esprit.autoloc.autolocapi.domain.StatutVehicule;
import tn.esprit.autoloc.autolocapi.domain.Vehicule;
import tn.esprit.autoloc.autolocapi.repository.AgenceRepository;
import tn.esprit.autoloc.autolocapi.repository.EquipementRepository;
import tn.esprit.autoloc.autolocapi.repository.VehiculeRepository;
import tn.esprit.autoloc.autolocapi.validation.VehiculeValidator;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class VehiculeService {

    private final VehiculeRepository vehiculeRepository;
    private final AgenceRepository agenceRepository;
    private final EquipementRepository equipementRepository;
    private final VehiculeValidator vehiculeValidator;
    private final JournalisationService journalisationService;

    public VehiculeService(
            VehiculeRepository vehiculeRepository,
            AgenceRepository agenceRepository,
            EquipementRepository equipementRepository,
            VehiculeValidator vehiculeValidator,
            JournalisationService journalisationService) {
        this.vehiculeRepository = vehiculeRepository;
        this.agenceRepository = agenceRepository;
        this.equipementRepository = equipementRepository;
        this.vehiculeValidator = vehiculeValidator;
        this.journalisationService = journalisationService;
    }

    public List<Vehicule> findAll() {
        return vehiculeRepository.findAll();
    }

    public Optional<Vehicule> findById(Long id) {
        return vehiculeRepository.findById(id);
    }

    public List<Vehicule> findByMarque(String marque) {
        return vehiculeRepository.findByMarque(marque);
    }

    public List<Vehicule> findByAgenceId(Long idAgence) {
        if (!agenceRepository.existsById(idAgence)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Agence introuvable");
        }
        return vehiculeRepository.findByAgence_IdAgence(idAgence);
    }

    public List<Object[]> compterVehiculesParAgence() {
        List<Object[]> resultats = new ArrayList<>();
        for (Agence agence : agenceRepository.findAll()) {
            resultats.add(new Object[] {
                    agence,
                    vehiculeRepository.countByAgence_IdAgence(agence.getIdAgence())
            });
        }
        return resultats;
    }

    public List<Vehicule> findByCategorie(CategorieVehicule categorie) {
        return vehiculeRepository.findByCategorie(categorie);
    }

    public List<Vehicule> findDisponibles() {
        return vehiculeRepository.findByStatut(StatutVehicule.DISPONIBLE);
    }

    public List<Vehicule> findByMarqueContaining(String chaine) {
        return vehiculeRepository.findByMarqueContainingIgnoreCase(chaine);
    }

    public List<Vehicule> findByModeleStartingWith(String chaine) {
        return vehiculeRepository.findByModeleStartingWithIgnoreCase(chaine);
    }

    public List<Vehicule> findTarifSuperieurA100() {
        return vehiculeRepository.findByTarifJournalierGreaterThan(BigDecimal.valueOf(100));
    }

    public List<Vehicule> findTarifInferieurA50() {
        return vehiculeRepository.findByTarifJournalierLessThan(BigDecimal.valueOf(50));
    }

    public List<Vehicule> findTarifSuperieurOuEgalA80() {
        return vehiculeRepository.findByTarifJournalierGreaterThanEqual(BigDecimal.valueOf(80));
    }

    public List<Vehicule> findDisponiblesByMarque(String marque) {
        return vehiculeRepository.findByMarqueAndStatut(marque, StatutVehicule.DISPONIBLE);
    }

    public List<Vehicule> findByCategorieSuvOuBerline() {
        return vehiculeRepository.findByCategorieOrCategorie(
                CategorieVehicule.SUV,
                CategorieVehicule.BERLINE);
    }

    public List<Vehicule> findByMarqueAvecTarifInferieurA100(String marque) {
        return vehiculeRepository.findByMarqueAndTarifJournalierLessThan(marque, BigDecimal.valueOf(100));
    }

    public List<Vehicule> findDisponiblesTriesParTarifCroissant() {
        return vehiculeRepository.findByStatutOrderByTarifJournalierAsc(StatutVehicule.DISPONIBLE);
    }

    public List<Vehicule> findTriesParTarifDecroissant() {
        return vehiculeRepository.findAllByOrderByTarifJournalierDesc();
    }

    public Vehicule save(Vehicule vehicule) {
        return saveValidated(vehicule);
    }

    @Transactional
    public Vehicule save(Vehicule vehicule, Long idAgence, List<Long> idsEquipements) {
        vehicule.setAgence(idAgence == null
                ? null
                : agenceRepository.findById(idAgence)
                        .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Agence introuvable")));
        if (idsEquipements == null) {
            vehicule.setEquipements(null);
        } else {
            List<Long> uniqueIds = idsEquipements.stream().distinct().toList();
            List<Equipement> equipements = equipementRepository.findAllById(uniqueIds);
            if (equipements.size() != uniqueIds.size()) {
                throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Équipement introuvable");
            }
            vehicule.setEquipements(equipements);
        }
        return saveValidated(vehicule);
    }

    private Vehicule saveValidated(Vehicule vehicule) {
        vehiculeValidator.valider(vehicule);
        Vehicule vehiculeEnregistre = vehiculeRepository.save(vehicule);
        journalisationService.journaliserEnregistrementVehicule(vehiculeEnregistre.getIdVehicule());
        return vehiculeEnregistre;
    }

    public void deleteById(Long id) {
        vehiculeRepository.deleteById(id);
        journalisationService.journaliserSuppressionVehicule(id);
    }

    public boolean existsById(Long id) {
        return vehiculeRepository.existsById(id);
    }

}
