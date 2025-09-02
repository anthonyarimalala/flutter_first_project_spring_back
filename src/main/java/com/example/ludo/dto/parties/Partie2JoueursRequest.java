package com.example.ludo.dto.parties;

import java.sql.Timestamp;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Partie2JoueursRequest {
    private Double mise;
    private Timestamp heure_debut;
}
