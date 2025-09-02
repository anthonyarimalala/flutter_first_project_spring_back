package com.example.ludo.repository.parties;

import java.util.List;

import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.example.ludo.entity.parties.Partie2Joueurs;

public interface Partie2JoueursRepository extends JpaRepository<Partie2Joueurs, Long> {

    @Query("SELECT p FROM Partie2Joueurs p " +
           "WHERE (p.joueur1.id = :userId OR p.joueur2.id = :userId) " +
           "AND p.gagnant IS NULL " +
           "ORDER BY p.heureDebut ASC")
    List<Partie2Joueurs> findPartiesEnCoursByUser(@Param("userId") Long userId, Pageable pageable);

    @Query("SELECT p FROM Partie2Joueurs p")
    List<Partie2Joueurs> findParties(@Param("userId") Long userId, Pageable pageable);

    // @Query("SELECT p FROM Partie2Joueurs p " +
    //        "WHERE (p.joueur1.id != :userId AND p.joueur2.id != :userId) " +
    //        "AND p.gagnant IS NULL " +
    //        "ORDER BY p.heureDebut ASC")
    // List<Partie2Joueurs> findParties(@Param("userId") Long userId, Pageable pageable);

}
