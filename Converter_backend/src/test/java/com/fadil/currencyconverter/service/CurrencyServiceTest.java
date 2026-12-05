package com.fadil.currencyconverter.service;

import com.fadil.currencyconverter.client.FrankfurterClient;
import com.fadil.currencyconverter.dto.CurrencyDTO;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.Mockito.*;

public class CurrencyServiceTest {

    private FrankfurterClient frankfurterClient;
    private CurrencyService currencyService;

    @BeforeEach
    void setUp() {
        frankfurterClient = mock(FrankfurterClient.class);
        currencyService = new CurrencyService(frankfurterClient);
    }

    @Test
    void shouldReturnCurrenciesSuccessfully() {

        // Préparer les données et le comportement simulé.
        CurrencyDTO euro = new CurrencyDTO();
        euro.setIsoCode("EUR");
        euro.setName("Euro");
        euro.setSymbol("€");

        CurrencyDTO dollar = new CurrencyDTO();
        dollar.setIsoCode("USD");
        dollar.setName("United States Dollar");
        dollar.setSymbol("$");

        List<CurrencyDTO> currencies = List.of(euro, dollar);

        when(frankfurterClient.getCurrencies())
                .thenReturn(currencies);

        // 	Exécuter la méthode que nous voulons tester.
        List<CurrencyDTO> result = currencyService.getCurrencies();

        // Vérifier que le résultat correspond à nos attentes.
        assertNotNull(result);
        assertEquals(2, result.size());
        assertEquals("EUR", result.get(0).getIsoCode());
        assertEquals("USD", result.get(1).getIsoCode());

        //Vérifier que le client a été appelé une seule fois
        verify(frankfurterClient, times(1)).getCurrencies();

    }

}
