package com.fadil.currencyconverter.service;

import com.fadil.currencyconverter.client.FrankfurterClient;
import com.fadil.currencyconverter.dto.CurrencyDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
@Cacheable("currencies")
public class CurrencyService {

    private final FrankfurterClient frankfurterClient;

    public List<CurrencyDTO> getCurrencies(){
        return frankfurterClient.getCurrencies();
    }
}
