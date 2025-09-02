package com.example.ludo.controller.game_transaction;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
// import org.springframework.web.client.RestTemplate;

import com.example.ludo.dto.UserTransactionDto;
import com.example.ludo.entity.User;
import com.example.ludo.service.UserService;
import com.example.ludo.service.game_transaction.UserTransactionService;
import com.example.ludo.validation.FieldErrorDetails;
import com.example.ludo.validation.ValidationErrorResponse;

import jakarta.validation.Valid;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;



@RestController
@RequestMapping("/api/transactions")
public class UserTransactionController {

    private final UserTransactionService userTransactionService;
    private final UserService userService;
    // private final RestTemplate restTemplate;

    // public UserTransactionController(UserTransactionService userTransactionService, UserService userService, RestTemplate restTemplate) {
    //     this.userTransactionService = userTransactionService;
    //     this.userService = userService;
    //     this.restTemplate = restTemplate;
    // }
    public UserTransactionController(UserTransactionService userTransactionService, UserService userService) {
        this.userTransactionService = userTransactionService;
        this.userService = userService;
    }

    @PostMapping("/mvola/out")
    public ResponseEntity<?> transactionOut(@Valid @RequestBody UserTransactionDto userTransactionDto, BindingResult bindingResult) throws Exception {
        
        try {
            if (bindingResult.hasErrors()) {
                List<FieldErrorDetails> fieldErrors = bindingResult.getFieldErrors().stream()
                    .map(error -> new FieldErrorDetails(error.getField(), error.getDefaultMessage()))
                    .collect(Collectors.toList());
                ValidationErrorResponse errorResponse = new ValidationErrorResponse(fieldErrors);
                return ResponseEntity.badRequest().body(errorResponse);
            }
    
            User userLogged = userService.getAuthenticatedUser();
            userTransactionService.makeTransaction(userLogged, userTransactionDto.getMontant()*-1, 200);
    
            return ResponseEntity.ok(Map.of("message", "Retrait effectué !"));
        } catch (Exception e) {
            return ResponseEntity
                    .status(HttpStatus.BAD_REQUEST)
                    .body(Map.of("error", e.getMessage()));
            }
        
    }

    @PostMapping("/mvola/in")
    public ResponseEntity<?> transactionIn(@Valid @RequestBody UserTransactionDto userTransactionDto, BindingResult bindingResult) throws Exception {

        if (bindingResult.hasErrors()) {
            List<FieldErrorDetails> fieldErrors = bindingResult.getFieldErrors().stream()
                .map(error -> new FieldErrorDetails(error.getField(), error.getDefaultMessage()))
                .collect(Collectors.toList());
            ValidationErrorResponse errorResponse = new ValidationErrorResponse(fieldErrors);
            return ResponseEntity.badRequest().body(errorResponse);
        }

        User userLogged = userService.getAuthenticatedUser();
        userTransactionService.makeTransaction(userLogged, userTransactionDto.getMontant(), 200);

        // Effectuer l'appel API externe
        // String apiUrl = "https://api.externe.com/validate";  // L'URL de l'API externe
        // ResponseEntity<String> apiResponse = callExternalApi(apiUrl);

        // if (apiResponse.getStatusCode().is2xxSuccessful()) {
        //     // Si l'API retourne 200 OK
        //     return ResponseEntity.ok("Dépôt effectué avec succès !");
        // } else {
        //     // Gérer les autres statuts HTTP
        //     return ResponseEntity.status(apiResponse.getStatusCode()).body("Erreur API : " + apiResponse.getBody());
        // }

        return ResponseEntity.ok(Map.of("message", "Dépôt effectué !"));
    }

    /*
    private ResponseEntity<String> callExternalApi(String apiUrl) {
        try {
            return restTemplate.getForEntity(apiUrl, String.class);  // Appel GET à l'API externe

        //     UserTransactionDto userTransactionDto = new UserTransactionDto();
        //     userTransactionDto.setNumeroTelephone("0340000000");
        //     userTransactionDto.setMontant(100.00);
        //     userTransactionDto.setType('D');

        //     ResponseEntity<String> response = restTemplate.postForEntity(
        // "https://api.externe.com/transaction", userTransactionDto, String.class);

        // UserTransactionDto userTransactionDto = new UserTransactionDto();
        // userTransactionDto.setNumeroTelephone("0340000000");
        // userTransactionDto.setMontant(150.00);
        // userTransactionDto.setType('C');

        // restTemplate.put("https://api.externe.com/transaction/{id}", userTransactionDto, "12345");
        } catch (Exception e) {
            return ResponseEntity.status(500).body("Erreur de connexion à l'API externe : " + e.getMessage());
        }
    }
    */
    

}
