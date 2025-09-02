package com.example.ludo.controller.game_transaction;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.ludo.entity.User;
import com.example.ludo.repository.game_transaction.UserSoldeRepository;
import com.example.ludo.service.UserService;

import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;


@RestController
@RequestMapping("/api/solde")
public class UserSoldeController {

    private final UserSoldeRepository userSoldeRepository;
    private final UserService userService;

    public UserSoldeController(UserSoldeRepository userSoldeRepository, UserService userService) {
        this.userSoldeRepository = userSoldeRepository;
        this.userService = userService;
    }

    @GetMapping
    public ResponseEntity<Map<String, Object>> getSolde() {
        User userLogged = userService.getAuthenticatedUser();

        if (userLogged == null) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body(Map.of("message", "Utilisateur non authentifié"));
        }

        Double solde = userSoldeRepository.findSoldeByUserId(userLogged.getId());

        if (solde == null) {
            return ResponseEntity.ok(Map.of("solde", 0));
        }

        // Retourner le solde de l'utilisateur dans une réponse JSON
        return ResponseEntity.ok(Map.of("solde", solde));
    }
    


}
