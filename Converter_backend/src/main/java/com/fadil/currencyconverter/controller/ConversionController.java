package com.fadil.currencyconverter.controller;

import com.fadil.currencyconverter.dto.ConversionRequestDTO;
import com.fadil.currencyconverter.dto.ConversionResponseDTO;
import com.fadil.currencyconverter.service.ConversionService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/conversions")
@RequiredArgsConstructor
public class ConversionController {

    private final ConversionService conversionService;

    @PostMapping
    public ConversionResponseDTO conversion(@Valid @RequestBody ConversionRequestDTO requestDTO){

        return conversionService.conversion(requestDTO);
    }


}
