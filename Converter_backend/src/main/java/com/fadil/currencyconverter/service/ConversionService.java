package com.fadil.currencyconverter.service;

import com.fadil.currencyconverter.client.FrankfurterClient;
import com.fadil.currencyconverter.dto.ConversionRequestDTO;
import com.fadil.currencyconverter.dto.ConversionResponseDTO;
import com.fadil.currencyconverter.dto.ExchangeRateResponseDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ConversionService {

    private final FrankfurterClient frankfurterClient;

    public ConversionResponseDTO conversion(ConversionRequestDTO requestDTO){

        //RECUP DU TAUX DE CHANGE
        ExchangeRateResponseDTO exchangeRateResponseDTO = frankfurterClient.getExchangeRate(
                requestDTO.getBaseCurrency(),
                requestDTO.getTargetCurrency()
        );

        //CALCUL DU MONTANT CONVERTI
        var convertAmount = requestDTO.getAmount().multiply(exchangeRateResponseDTO.getRate());

        //PRÉPARATION DE LA RESPONSE
        return new ConversionResponseDTO(
                requestDTO.getAmount(),
                requestDTO.getBaseCurrency(),
                requestDTO.getTargetCurrency(),
                exchangeRateResponseDTO.getRate(),
                convertAmount,
                exchangeRateResponseDTO.getDate()
        );
    }

}
