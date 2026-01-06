package com.aghatec.ms_emprunt15.entities;


import jakarta.persistence.*;
import lombok.*;


@Entity
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class Emprunt {

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idEmprunt;
    private LocalData dateEmrunt;
    private LocalData dateRetour;

    private String idLivre;
    private String idEtudient;
    @Transient
    private EtudientDTO etudient;
    @Transient
    private LivreDTO livre;

}
