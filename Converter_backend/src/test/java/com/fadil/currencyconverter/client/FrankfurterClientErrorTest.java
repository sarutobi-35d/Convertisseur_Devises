package com.fadil.currencyconverter.client;

import com.fadil.currencyconverter.exception.ExchangeRateProviderException;
import org.junit.jupiter.api.Test;
import org.springframework.http.HttpStatus;
import org.springframework.test.web.client.MockRestServiceServer;
import org.springframework.web.client.RestClient;

import java.io.IOException;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.springframework.test.web.client.match.MockRestRequestMatchers.requestTo;
import static org.springframework.test.web.client.response.MockRestResponseCreators.withException;
import static org.springframework.test.web.client.response.MockRestResponseCreators.withStatus;

public class FrankfurterClientErrorTest {

    //L'API EXTERNE RETOURNE UNE ERREUR HTTP
    @Test
    void shouldThrowExchangeRateProviderExceptionWhenProviderReturnsHttpError() {

        RestClient.Builder builder = RestClient.builder()
                .baseUrl("http://test");

        MockRestServiceServer mockServer = MockRestServiceServer.bindTo(builder).build();

        FrankfurterClient client = new FrankfurterClient(builder.build());

        mockServer.expect(requestTo("http://test/rate/EUR/USD"))
                .andRespond(withStatus(HttpStatus.NOT_FOUND));

        assertThrows(ExchangeRateProviderException.class,
                () -> client.getExchangeRate("EUR", "USD"));

        mockServer.verify();
    }

    //ERREUR DE CONNEXION À L'API
    @Test
    void shouldThrowExchangeRateProviderExceptionWhenProviderIsUnavailable() {

        RestClient.Builder builder = RestClient.builder()
                .baseUrl("http://test");

        MockRestServiceServer mockServer = MockRestServiceServer.bindTo(builder).build();

        FrankfurterClient client = new FrankfurterClient(builder.build());

        mockServer.expect(requestTo("http://test/rate/EUR/USD"))
                .andRespond(withException(new IOException("Connection failed")));

        assertThrows(ExchangeRateProviderException.class,
                () -> client.getExchangeRate("EUR", "USD"));

        mockServer.verify();
    }
}
