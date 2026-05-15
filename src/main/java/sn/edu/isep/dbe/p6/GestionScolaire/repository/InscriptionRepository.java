package sn.edu.isep.dbe.p6.GestionScolaire.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import sn.edu.isep.dbe.p6.GestionScolaire.entity.Inscription;

public interface InscriptionRepository extends JpaRepository<Inscription, Integer> {
}
