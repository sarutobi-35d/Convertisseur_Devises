package com.fadil.currencyconverter.client;

import com.fadil.currencyconverter.dto.ExchangeRateResponseDTO;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
public class FrankfurterClientTest {

    @Autowired
    private FrankfurterClient frankfurterClient;

    @Test
    void shouldRetrieveExchangeRate(){

        //PRÉPARER LES DONNÉES POUR LE TEST
        String base = "EUR";
        String quote = "USD";

        //EXÉCUTER LA MÉTHODE QUE NOUS VOULONS TESTER
        ExchangeRateResponseDTO responseDTO = frankfurterClient.getExchangeRate(base, quote);

        //VÉRIFIER QUE LE RÉSULTAT CORRESPOND À NOS ATTENTES... Assert
        assertNotNull(responseDTO);
        assertEquals("EUR", responseDTO.getBase());
        assertEquals("USD", responseDTO.getQuote());

        assertNotNull(responseDTO.getRate());

        System.out.println("Taux récupéré: " + responseDTO.getRate());
        System.out.println("Date du taux: " + responseDTO.getDate());

    }

}
