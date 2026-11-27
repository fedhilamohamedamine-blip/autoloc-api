package tn.esprit.autoloc.autolocapi.repository;

import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import tn.esprit.autoloc.autolocapi.domain.Vehicule;

import java.util.List;
import java.util.Optional;

public interface VehiculeRepository extends JpaRepository<Vehicule, Long> {

    @Override
    @EntityGraph(attributePaths = {"agence", "equipements"})
    List<Vehicule> findAll();

    @Override
    @EntityGraph(attributePaths = {"agence", "equipements"})
    Optional<Vehicule> findById(Long id);
}
