package sn.edu.isep.dbe.p6.GestionScolaire.Dto;
import lombok.*;
import sn.edu.isep.dbe.p6.GestionScolaire.entity.Genre;
import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class InscriptionDto {
    private String nom;
    private String prenom;
    private Genre genre;
    private Boolean etranger;
    private int promo;

    private String adresse;
    private String telephone;
    private  LocalDate dateInscription;
    private  Double montant;
    private String adresseRecuBus;
    private  String email;
}
