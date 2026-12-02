package com.fadil.currencyconverter.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ConversionResponseDTO {

    private BigDecimal amount;              //Montant initial
    private String baseCurrency;            //Devise de depart
    private String targetCurrency;          //Devise cible
    private BigDecimal exchangeRate;        //Taux utilisé
    private BigDecimal convertedAmount;     //Résultat de la conversion
    private LocalDate rateDate;             //Date du taux appliqué

}
