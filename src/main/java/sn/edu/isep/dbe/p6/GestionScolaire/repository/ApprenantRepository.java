package sn.edu.isep.dbe.p6.GestionScolaire.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import sn.edu.isep.dbe.p6.GestionScolaire.entity.Apprenant;

import java.util.Optional;

public interface ApprenantRepository extends JpaRepository<Apprenant, Integer> {
    Optional<Apprenant> findByEmail(String email);
}
