package com.fadil.currencyconverter.controller;

import com.fadil.currencyconverter.dto.CurrencyDTO;
import com.fadil.currencyconverter.service.ConversionService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/currencies")
@RequiredArgsConstructor
public class CurrencyController {

    private final ConversionService conversionService;

    @GetMapping
    public List<CurrencyDTO> getCurrencies(){

        return conversionService.getCurrencies();
    }

}
