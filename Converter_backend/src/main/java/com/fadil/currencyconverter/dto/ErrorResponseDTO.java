package com.fadil.currencyconverter.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL) //PERMET À Jackson DE NE PAS INCLURE DANS LE Json LES PTÉS AVEC LA VALEUR null.
public class ErrorResponseDTO {

    private LocalDateTime timestamp;        //Date et heure de l'erreur
    private int status;                     //Code HTTP
    private String error;                   //Libellé de l'erreur
    private String message;                 //Explication pour le Frontend
    private List<String> messages;          //Explication pour le Frontend (cas de plusieurs erreurs)
}
