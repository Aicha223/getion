package sn.edu.isep.dbe.p6.GestionScolaire.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;
@Getter
@Setter
@Entity
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Table(name = "Inscription")
public class Inscription {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(nullable = false)
    private LocalDate dateInscription;

    @Column(nullable = false)
    private  Double montant;

    private String adresseRecuBus;
    private  String email;

    @JoinColumn(nullable = false)
    @ManyToOne
    private Apprenant apprenant;
}
