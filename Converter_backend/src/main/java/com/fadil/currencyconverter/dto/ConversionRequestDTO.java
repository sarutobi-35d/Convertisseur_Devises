package com.fadil.currencyconverter.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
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

    @NotNull(message = "Le montant est obligatoire")
    @DecimalMin(value = "0.0", inclusive = false, message = "Le montant doit etre positif")
    private BigDecimal amount;          //Montant initial

    @NotBlank(message = "La devise de départ est obligatoire")
    private String baseCurrency;        //Devise de depart

    @NotBlank(message = "La devise cible est obligatoire")
    private String targetCurrency;      //Devise cible

}
