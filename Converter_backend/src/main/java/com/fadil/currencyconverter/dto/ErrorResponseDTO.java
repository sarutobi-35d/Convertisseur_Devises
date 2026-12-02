package com.fadil.currencyconverter.dto;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
public class ErrorResponseDTO {

    private LocalDateTime timestamp;        //Date et heure de l'erreur
    private int status;                     //Code HTTP
    private String error;                   //Libellé de l'erreur
    private String message;                 //Explication pour le Frontend
}
