package sn.edu.isep.dbe.p6.GestionScolaire.repository;

import jakarta.transaction.Transactional;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import sn.edu.isep.dbe.p6.GestionScolaire.Dto.InscriptionDto;
import sn.edu.isep.dbe.p6.GestionScolaire.entity.Apprenant;
import sn.edu.isep.dbe.p6.GestionScolaire.entity.Inscription;

import java.util.Optional;

@Slf4j
@Service
public class InscriptionService {
    private final ApprenantRepository apprenantRepository;
    private final InscriptionRepository inscriptionRepository;

    public InscriptionService(ApprenantRepository apprenantRepository, InscriptionRepository inscriptionRepository) {
        this.apprenantRepository = apprenantRepository;
        this.inscriptionRepository = inscriptionRepository;
    }

    @Transactional
    public void inscrire(InscriptionDto inscriptionDto) {
        String email = inscriptionDto.getEmail();
        Optional<Apprenant> apprenantEmail = apprenantRepository.findByEmail(email);

        Apprenant apprenant;
        if (apprenantEmail.isPresent()) {
            log.info("apprenant dont l'email est '{}' existe deja", email);
            apprenant = apprenantEmail.get();
        } else {
            log.info("apprenant dont l'email est '{}' n'existe pas donc il sera cree", email);
            apprenant = Apprenant.builder()
                    .prenom(inscriptionDto.getPrenom())
                    .nom(inscriptionDto.getNom())
                    .etranger(inscriptionDto.getEtranger())
                    .adresse(inscriptionDto.getAdresse())
                    .email(inscriptionDto.getEmail())
                    .promo(inscriptionDto.getPromo())
                    .genre(inscriptionDto.getGenre())
                    .telephone(inscriptionDto.getTelephone())
                    .build();
            apprenantRepository.save(apprenant);
        }

        Inscription inscription1 = Inscription.builder()
                .dateInscription(inscriptionDto.getDateInscription())
                .montant(inscriptionDto.getMontant())
                .adresseRecuBus(inscriptionDto.getAdresseRecuBus())
                .email(inscriptionDto.getEmail())
                .apprenant(apprenant)
                .build();
        inscriptionRepository.save(inscription1);
    }
}
