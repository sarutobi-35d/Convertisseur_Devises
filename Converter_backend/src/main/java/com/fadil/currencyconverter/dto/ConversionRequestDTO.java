package com.fadil.currencyconverter.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ConversionRequestDTO {

    private BigDecimal amount;          //Montant initial
    private String baseCurrency;        //Devise de depart
    private String targetCurrency;      //Devise cible

}
