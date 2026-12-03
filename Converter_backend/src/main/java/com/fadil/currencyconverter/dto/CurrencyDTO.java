package com.fadil.currencyconverter.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class CurrencyDTO {

    @JsonProperty("iso_code")
    private String isoCode;
    private String name;
    private String symbol;
}
