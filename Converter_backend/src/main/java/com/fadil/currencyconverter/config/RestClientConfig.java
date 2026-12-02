package com.fadil.currencyconverter.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestClient;

// CLASSE DE CONFIGURATION DU CLIENT HTTP(API EXTERNE).
//ÉVITE DE DEVOIR REPÉTER CHAQUE FOIS L'ADRESSE DE L'API EXTERNE DANS CHAQUE APPEL.

@Configuration
public class RestClientConfig {

    @Value("${franckfurter.api.base-url}")
    private String apiBaseUrl;

    @Bean
    public RestClient apiExterneRestClient(){

        return RestClient.builder()
                .baseUrl(apiBaseUrl)
                .build();
    }

}
