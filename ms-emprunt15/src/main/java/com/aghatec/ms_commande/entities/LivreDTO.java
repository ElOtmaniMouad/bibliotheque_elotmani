package com.aghatec.ms_empunt15.entities;

import lombok.*;
@Getter @Setter @NoArgsConstructor  @AllArgsConstructor @Builder
public class LivreDTO {
    private String id;
    private String titre;
    private String auteur;
    private String description;
}
