package sn.edu.isep.dbe.p6.GestionScolaire.init;

import org.springframework.boot.CommandLineRunner;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;
import sn.edu.isep.dbe.p6.GestionScolaire.entity.Apprenant;
import sn.edu.isep.dbe.p6.GestionScolaire.repository.ApprenantRepository;

@Component
@Order(5)
public class initApprenant implements CommandLineRunner {
    private final ApprenantRepository apprenantRepository;

    public initApprenant(ApprenantRepository apprenantRepository) {
        this.apprenantRepository = apprenantRepository;
    }

    @Override
    public void run(String... args) throws Exception {
        System.out.println("Initialisation des Apprenants");

        Apprenant a1 = new Apprenant();
        a1.setPrenom("Aicha");
        a1.setNom("Sadio");
        a1.setAdresse("Dakar");
        apprenantRepository.save(a1);

        Apprenant a2 = new Apprenant();
        a2.setPrenom("Amy");
        a2.setNom("Ndiaye");
        a2.setAdresse("Thies");
        apprenantRepository.save(a2);
    }
}
