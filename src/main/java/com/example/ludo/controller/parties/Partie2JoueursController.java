package com.example.ludo.controller.parties;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.ludo.dto.parties.Partie2JoueursRequest;
import com.example.ludo.entity.User;
import com.example.ludo.entity.parties.Partie2Joueurs;
import com.example.ludo.service.UserService;
import com.example.ludo.service.parties.Partie2JoueursService;

import java.util.List;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.GetMapping;




@RestController
@RequestMapping("/api/parties/2j")
public class Partie2JoueursController {
    private final Partie2JoueursService partie2JoueursService;
    private final UserService userService;

    public Partie2JoueursController(Partie2JoueursService partie2JoueursService, UserService userService) {
        this.partie2JoueursService = partie2JoueursService;
        this.userService = userService;
    }

    @GetMapping("/all")
    public List<Partie2Joueurs> getAllParties() {
        try {
            User userLogged = userService.getAuthenticatedUser();
            List<Partie2Joueurs> parties = partie2JoueursService.getAllParties(userLogged);
            return parties;
        } catch (Exception e) {
            return null;
        }
    }

    // @GetMapping("/all")
    // public ResponseEntity<Map<String, List<Partie2Joueurs>>> getAllParties() {
    //     try {
    //         User userLogged = userService.getAuthenticatedUser();
    //         if (userLogged == null) {
    //             return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
    //                     .body(Map.of("message", List.of())); // renvoyer une liste vide en map pour le type générique
    //         }
    //         List<Partie2Joueurs> parties = partie2JoueursService.getAllParties(userLogged);
    //         return ResponseEntity.ok(Map.of("all_parties", parties));
    //     } catch (Exception e) {
    //         return ResponseEntity.status(HttpStatus.BAD_REQUEST)
    //                 .body(Map.of("error", List.of())); // pareil pour type générique
    //     }
    // }
    

    @PostMapping("/creer")
    public ResponseEntity<Map<String, String>> creerPartie(@RequestBody Partie2JoueursRequest partie2JoueursRequest) throws Exception {
        try{
            User userLogged = userService.getAuthenticatedUser();
            if (userLogged == null) {
                return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                        .body(Map.of("message", "Utilisateur non authentifié"));
            }
            // Appel service
            String message = partie2JoueursService.creerPartie(userLogged, 
                    partie2JoueursRequest.getMise(), 
                    partie2JoueursRequest.getHeure_debut());
            // Retour succès
            return ResponseEntity.ok(Map.of(
                    "status", "success",
                    "message", message
            )); 
        } catch(Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
            .body(Map.of("error", e.getMessage()));
        }
    }

    @PutMapping("/annuler/{id_partie}")
    public ResponseEntity<Map<String, String>> annulerPartie(@PathVariable("id_partie") Long id_partie) {
        try {
            User userLogged = userService.getAuthenticatedUser();
            if (userLogged == null) {
                return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                        .body(Map.of("message", "Utilisateur non authentifié"));
            }
            String message = partie2JoueursService.annulerPartie(id_partie, userLogged.getId());
            return ResponseEntity.ok(Map.of(
                        "status", "success",
                        "message", message
            ));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
            .body(Map.of("error", e.getMessage()));
        }
    }

    @PutMapping("/rejoindre/{id_partie}")
    public ResponseEntity<Map<String, String>> rejoindrePartie(@PathVariable("id_partie") Long id_partie) {
        try {
            User userLogged = userService.getAuthenticatedUser();
            if (userLogged == null) {
                return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                        .body(Map.of("message", "Utilisateur non authentifié"));
            }
            String message = partie2JoueursService.rejoindrePartie(id_partie, userLogged);
            return ResponseEntity.ok(Map.of(
                        "status", "success",
                        "message", message
            ));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
            .body(Map.of("error", e.getMessage()));
        }
    }

    
    
}
