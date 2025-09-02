package com.example.ludo.service.parties;




import java.sql.Timestamp;
import java.util.List;

import org.springframework.stereotype.Service;

import com.example.ludo.entity.User;
import com.example.ludo.entity.parties.Partie2Joueurs;

@Service
public interface PartieService {

    String annulerPartie(Long id_partie, Long id_user) throws Exception;
    String rejoindrePartie(Long id_partie, User user) throws Exception;
    String creerPartie(User user, double mise, Timestamp heure_debut) throws Exception;
    List<Partie2Joueurs> getMesPartiesEnCours(User user) throws Exception;
    List<Partie2Joueurs> getAllParties(User user) throws Exception;
    // Boolean isCreator(Long id_partie, Long id_user) throws Exception;

}
