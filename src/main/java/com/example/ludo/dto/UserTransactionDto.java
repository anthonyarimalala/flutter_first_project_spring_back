package com.example.ludo.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class UserTransactionDto {

    @NotNull(message = "Précisez le numéro de téléphone")
    @Size(min = 10, max = 10, message = "Le numéro n'est pas conforme, verifier que c'est de cette forme 0340000000")
    String numeroTelephone;

    @NotNull(message = "Le montant ne peut pas être vide")
    // @Size(min = 500, max = 20000000, message = "Le montant doit être au moins 500 Ar")
    Double montant;

    String raison;

}
