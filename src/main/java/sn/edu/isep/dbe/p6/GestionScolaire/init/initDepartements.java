package sn.edu.isep.dbe.p6.GestionScolaire.init;

import org.springframework.boot.CommandLineRunner;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

@Component
@Order(2)
public class initDepartements implements CommandLineRunner{

    @Override
    public void run(final String... args) throws Exception {
       System.out.println("Initialisations des Departements");
}
    
}
