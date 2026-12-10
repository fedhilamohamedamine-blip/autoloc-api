package tn.esprit.autoloc.autolocapi.repository;

import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import tn.esprit.autoloc.autolocapi.domain.Vehicule;
import tn.esprit.autoloc.autolocapi.domain.CategorieVehicule;
import tn.esprit.autoloc.autolocapi.domain.StatutVehicule;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

public interface VehiculeRepository extends JpaRepository<Vehicule, Long> {

    @Override
    @EntityGraph(attributePaths = {"agence", "equipements"})
    List<Vehicule> findAll();

    @Override
    @EntityGraph(attributePaths = {"agence", "equipements"})
    Optional<Vehicule> findById(Long id);

    List<Vehicule> findByMarque(String marque);

    List<Vehicule> findByCategorie(CategorieVehicule categorie);

    List<Vehicule> findByStatut(StatutVehicule statut);

    List<Vehicule> findByMarqueContainingIgnoreCase(String chaine);

    List<Vehicule> findByModeleStartingWithIgnoreCase(String chaine);

    List<Vehicule> findByTarifJournalierGreaterThan(BigDecimal tarif);

    List<Vehicule> findByTarifJournalierLessThan(BigDecimal tarif);

    List<Vehicule> findByTarifJournalierGreaterThanEqual(BigDecimal tarif);

    List<Vehicule> findByMarqueAndStatut(String marque, StatutVehicule statut);

    List<Vehicule> findByCategorieOrCategorie(CategorieVehicule premiereCategorie, CategorieVehicule secondeCategorie);

    List<Vehicule> findByMarqueAndTarifJournalierLessThan(String marque, BigDecimal tarif);

    List<Vehicule> findByStatutOrderByTarifJournalierAsc(StatutVehicule statut);

    List<Vehicule> findAllByOrderByTarifJournalierDesc();

    List<Vehicule> findByAgence_IdAgence(Long idAgence);

    long countByAgence_IdAgence(Long idAgence);
}
