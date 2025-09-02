package com.example.ludo.service.game_transaction;

import org.springframework.stereotype.Service;

import com.example.ludo.entity.User;
import com.example.ludo.entity.game_transaction.UserSolde;
import com.example.ludo.entity.game_transaction.UserTransaction;
import com.example.ludo.repository.game_transaction.UserSoldeRepository;
import com.example.ludo.repository.game_transaction.UserTransactionRepository;

@Service
public class UserTransactionService {

    private final UserTransactionRepository userTransactionRepository;
    private final UserSoldeRepository userSoldeRepository;

    public UserTransactionService(UserTransactionRepository userTransactionRepository, UserSoldeRepository userSoldeRepository){
        this.userTransactionRepository = userTransactionRepository;
        this.userSoldeRepository = userSoldeRepository;
    }

    public String makeTransaction(User user, Double montant, Integer status_before) throws Exception {

        switch (status_before) {
            case 400:
                return "Erreur 400 : Bad Request - La requête est malformée, veuillez vérifier vos paramètres.";
            case 401:
                return "Erreur 401 : Unauthorized - Vous n'êtes pas autorisé à effectuer cette transaction.";
            case 403:
                return "Erreur 403 : Forbidden - Accès interdit à cette ressource.";
            case 404:
                return "Erreur 404 : Not Found - La ressource demandée est introuvable.";
            case 405:
                return "Erreur 405 : Method Not Allowed - La méthode HTTP utilisée n'est pas autorisée pour cette ressource.";
            case 408:
                return "Erreur 408 : Request Timeout - Le serveur n'a pas pu traiter la requête dans les délais impartis.";
            case 409:
                return "Erreur 409 : Conflict - Conflit détecté lors de la transaction (doublon ou autre conflit).";
            case 422:
                return "Erreur 422 : Unprocessable Entity - La requête est bien formée mais contient des erreurs logiques.";
            case 500:
                return "Erreur 500 : Internal Server Error - Une erreur s'est produite côté serveur. Veuillez réessayer plus tard.";
            case 503:
                return "Erreur 503 : Service Unavailable - Le serveur est actuellement hors service. Veuillez réessayer plus tard.";
        }    

        

        UserSolde userSolde = this.userSoldeRepository.findByUserId(user.getId());

        // Si aucun solde trouvé, on crée un nouveau solde
        if (userSolde == null) {
        userSolde = new UserSolde();
        userSolde.setUser(user);

        // Si le montant est négatif (retrait) pour un nouvel utilisateur → rejet
        if (montant < 0) {
            throw new Exception("Impossible de faire un retrait sans solde existant.");
        }

        userSolde.setSolde(montant); // initialisation du solde
        } else {
        // Vérification pour un retrait (montant négatif)
        if (montant < 0) {
            double soldeActuel = userSolde.getSolde();
            double retrait = -montant;

            if (soldeActuel < retrait) {
                throw new Exception(
                    "Solde insuffisant. Votre solde est de " + soldeActuel +
                    " Ar. Vous essayez de retirer " + retrait + " Ar."
                );
            }
        }

        // Mise à jour du solde (dépôt ou retrait)
        userSolde.setSolde(userSolde.getSolde() + montant);
        }

    
        UserTransaction userTransaction = new UserTransaction();
        userTransaction.setIdUser(user.getId());
        userTransaction.setMontant(montant);
        this.userTransactionRepository.save(userTransaction);    
        
        this.userSoldeRepository.save(userSolde);
        return "Votre solde a été mis à jour";
    }
}
