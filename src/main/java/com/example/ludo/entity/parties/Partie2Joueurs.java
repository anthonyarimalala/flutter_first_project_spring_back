package com.example.ludo.entity.parties;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.sql.Timestamp; // ✅ le bon import

import com.example.ludo.entity.User;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@Entity
@Getter
@Setter
@Table(name = "partie_2joueurs")
public class Partie2Joueurs {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Relations avec User
    @ManyToOne(fetch = FetchType.LAZY)
@JoinColumn(name = "id_joueur1", nullable = false)
@JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
private User joueur1;

@ManyToOne(fetch = FetchType.LAZY)
@JoinColumn(name = "id_joueur2")
@JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
private User joueur2;

@ManyToOne(fetch = FetchType.LAZY)
@JoinColumn(name = "id_gagnant")
@JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
private User gagnant;

    // Détails de la partie
    @Column(nullable = false)
    private Double mise;

    /**
     * -1 = annulé
     *  0 = en attente
     *  1 = en cours
     *  2 = terminé
     */
    @Column(nullable = false)
    private Integer statut = 0;

    // Dates
    @Column(name = "created_at", columnDefinition = "TIMESTAMP DEFAULT CURRENT_TIMESTAMP")
    private Timestamp createdAt = new Timestamp(System.currentTimeMillis());

    @Column(name = "heure_debut")
    private Timestamp heureDebut;

    @Column(name = "heure_fin")
    private Timestamp heureFin;
}
