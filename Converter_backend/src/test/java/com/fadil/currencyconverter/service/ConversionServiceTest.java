package com.fadil.currencyconverter.service;

import com.fadil.currencyconverter.client.FrankfurterClient;
import com.fadil.currencyconverter.dto.ConversionRequestDTO;
import com.fadil.currencyconverter.dto.ConversionResponseDTO;
import com.fadil.currencyconverter.dto.ExchangeRateResponseDTO;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class ConversionServiceTest {

    @Mock
    private FrankfurterClient frankfurterClient;

    @InjectMocks
    private ConversionService conversionService;

    @Test
    void shouldConvertCurrencySuccessfully(){

        ConversionRequestDTO requestDTO = new ConversionRequestDTO();

        requestDTO.setAmount(new BigDecimal("100"));
        requestDTO.setBaseCurrency("EUR");
        requestDTO.setTargetCurrency("USD");

        ExchangeRateResponseDTO exchangeRateResponseDTO = new ExchangeRateResponseDTO();

        exchangeRateResponseDTO.setDate(LocalDate.of(2026, 12, 1));
        exchangeRateResponseDTO.setBase("EUR");
        exchangeRateResponseDTO.setQuote("USD");
        exchangeRateResponseDTO.setRate(new BigDecimal("1.16"));

        when(frankfurterClient.getExchangeRate("EUR", "USD"))
                .thenReturn(exchangeRateResponseDTO);

        ConversionResponseDTO conversionResponseDTO = conversionService.conversion(requestDTO);

        assertNotNull(conversionResponseDTO);
        assertEquals(new BigDecimal("100"), conversionResponseDTO.getAmount());
        assertEquals("EUR", conversionResponseDTO.getBaseCurrency());
        assertEquals("USD", conversionResponseDTO.getTargetCurrency());
        assertEquals(new BigDecimal("1.16"), conversionResponseDTO.getExchangeRate());
        assertEquals(new BigDecimal("116.00"), conversionResponseDTO.getConvertedAmount());
        assertEquals(LocalDate.of(2026, 12, 1), conversionResponseDTO.getRateDate());

    }

}
