package com.fadil.currencyconverter.service;

import com.fadil.currencyconverter.client.FrankfurterClient;
import com.fadil.currencyconverter.dto.CurrencyDTO;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.cache.CacheManager;
import org.springframework.test.context.bean.override.mockito.MockitoBean;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@SpringBootTest
public class CurrencyServiceCaheTest {

    @Autowired
    private CurrencyService currencyService;

    @MockitoBean
    private FrankfurterClient frankfurterClient;

    @Autowired
    private CacheManager cacheManager;

    @BeforeEach
    void setUp() {
        cacheManager.getCache("currencies").clear();
    }

    @Test
    void shouldUseCacheWhenCurrenciesAreRequestedMultipleTimes() {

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

        List<CurrencyDTO> firstResult = currencyService.getCurrencies();

        List<CurrencyDTO> secondResult = currencyService.getCurrencies();

        assertEquals(2, firstResult.size());
        assertEquals(2, secondResult.size());

        verify(frankfurterClient, times(1)).getCurrencies();
    }

}
