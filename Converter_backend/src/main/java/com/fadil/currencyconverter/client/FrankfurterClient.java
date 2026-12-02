package com.fadil.currencyconverter.client;

import com.fadil.currencyconverter.dto.ExchangeRateResponseDTO;
import com.fadil.currencyconverter.exception.ExchangeRateProviderException;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;
import org.springframework.web.client.ResourceAccessException;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.RestClientResponseException;

// CETTE CLASSE PERMET DE COMMUNIQUER AVEC L'API EXTERNE ET UTILISE RestClient CONFIGURÉ AVANT.
//C'EST LÀ QUE NOUS ECRIVONS LES METHODES RELATIVES AUX RESSOURCES QU'ON SOUHAITE CONSOMMÉES DU FOURNISSEUR EXTERNE.

@Component
public class FrankfurterClient {

    private final RestClient restClient;

    public FrankfurterClient(@Qualifier("apiExterneRestClient") RestClient restClient1){
        this.restClient = restClient1;
    }
    // @Qualifier PERMET DE SELECTIONNER PRÉCISEMENT LE Bean À INJECTER LORSQU'ON EN A BESOIN (DANS LE CAS DE ++ METHODS)


    //RECUP LE TAUX DE CHANGE ENTRE DEUX DEVISES AUPRÈS DE L'API EXTERNE
    public ExchangeRateResponseDTO getExchangeRate(String base, String quote){

        try {
            //base et quote SONT RESPECTIVEMENT LA DEVISE DE DÉPART ET LA DEVISE CIBLE
            return restClient.get()
                    .uri("/rate/{base}/{quote}", base, quote)
                    .retrieve()
                    .body(ExchangeRateResponseDTO.class);

        } catch (RestClientResponseException e){
            //RestClientResponseException EST UN EXCEPTION NATIVE DE RestClient
            throw new ExchangeRateProviderException("Le fournisseur d'API a retourné une erreur HTTP: " +
                    e.getStatusCode().value(), e);
        } catch (ResourceAccessException e){
            throw new ExchangeRateProviderException("Impossible de contacter le fournisseur d'API. ", e);
        }

    }

}
