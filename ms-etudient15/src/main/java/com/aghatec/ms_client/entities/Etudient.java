package com.aghatec.ms_etudient15.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.*;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Etudient {
    @Id
    // @GeneratedValue(strategy = GenerationType.IDENTITY)
    private String idEtudient;
    private String name;
    private String email;

}
