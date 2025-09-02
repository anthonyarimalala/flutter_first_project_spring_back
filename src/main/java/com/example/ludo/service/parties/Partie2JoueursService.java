package com.example.ludo.service.parties;

import java.sql.Timestamp;
import java.util.List;

import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import com.example.ludo.entity.User;
import com.example.ludo.entity.game_transaction.UserSolde;
import com.example.ludo.entity.parties.Partie2Joueurs;
import com.example.ludo.repository.game_transaction.UserSoldeRepository;
import com.example.ludo.repository.parties.Partie2JoueursRepository;

@Service
public class Partie2JoueursService implements PartieService {

    private Partie2JoueursRepository partie2JoueursRepository;
    private UserSoldeRepository userSoldeRepository;

    public Partie2JoueursService(Partie2JoueursRepository partie2JoueursRepository, UserSoldeRepository userSoldeRepository) {
        this.partie2JoueursRepository = partie2JoueursRepository;
        this.userSoldeRepository = userSoldeRepository;
    }

    @Override
    public String annulerPartie(Long id_partie, Long id_user) throws Exception {

        Partie2Joueurs partie2Joueurs = partie2JoueursRepository.findById(id_partie).orElse(null);
        if(partie2Joueurs == null) {
            throw new Exception("Cette partie n'existe plus");
        }

        if(partie2Joueurs.getJoueur1().getId() == id_user){
            throw new Exception("Vous ne pouvez pas quitter la partie car vous en etes le createur. La partie sera supprimee cinq minutes apres le depart si personne ne se presente.");
        } else if(partie2Joueurs.getJoueur2().getId() == id_user){
            partie2Joueurs.setJoueur2(null);

            UserSolde userSolde = userSoldeRepository.findByUserId(id_user);
            if (userSolde == null) {
                throw new Exception("Erreur lors de la consultation du solde");
            }
            // Frais de sortie en 10%
            userSolde.setSolde(userSolde.getSolde()+((9/10)*partie2Joueurs.getMise()));
            partie2JoueursRepository.save(partie2Joueurs);
        }
        return "Partie annulee avec succes";
    }

    @Override
    public String creerPartie(User user, double mise, Timestamp heure_debut) throws Exception {

        // trouver la partie en question
        Partie2Joueurs partie2Joueurs = new Partie2Joueurs();
        partie2Joueurs.setJoueur1(user);
        partie2Joueurs.setMise(mise);
        partie2Joueurs.setHeureDebut(heure_debut);

        // trouver son solde et enlever
        UserSolde userSolde = userSoldeRepository.findByUserId(user.getId());
        if (userSolde == null || userSolde.getSolde() < mise) {
            throw new Exception("Votre solde est insuffisant pour creer une partie de "+mise+" Ar");
        }
        userSolde.setSolde(userSolde.getSolde() - mise);

        // enregistrer
        partie2JoueursRepository.save(partie2Joueurs);
        userSoldeRepository.save(userSolde);

        return "Partie cree avec success";
    }

    @Override
    public String rejoindrePartie(Long id_partie, User user) throws Exception {

        UserSolde userSolde = userSoldeRepository.findByUserId(user.getId());
        Partie2Joueurs partie2Joueurs = partie2JoueursRepository.getReferenceById(id_partie);

        if (partie2Joueurs.getJoueur1().getId() == user.getId()){
            throw new Exception("Vous etes deja dans la partie");
        }
        if (partie2Joueurs.getJoueur2() != null) {
            if (partie2Joueurs.getJoueur2().getId() == user.getId()) {
                throw new Exception("Vous etes deja dans la partie");
            }
            throw new Exception("Vous ne pouvez pas rejoindre la partie, elle est pleine");
        }
        if (userSolde == null || userSolde.getSolde()<partie2Joueurs.getMise()) {
            throw new Exception("Solde insuffisant pour rejoindre la partie");
        }
        
        userSolde.setSolde(userSolde.getSolde() - partie2Joueurs.getMise());
        partie2Joueurs.setJoueur2(user);

        userSoldeRepository.save(userSolde);
        partie2JoueursRepository.save(partie2Joueurs);
        return "Vous avez rejoint la partie";
    }

    @Override
    public List<Partie2Joueurs> getMesPartiesEnCours(User user) throws Exception {
        Pageable limit = PageRequest.of(0, 5);
        return partie2JoueursRepository.findPartiesEnCoursByUser(user.getId(), limit);
    }

    @Override
    public List<Partie2Joueurs> getAllParties(User user) throws Exception {
        Pageable limit = PageRequest.of(0, 5);
        return partie2JoueursRepository.findParties(user.getId(), limit);
    }


    

}
