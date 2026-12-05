package com.fadil.currencyconverter.client;

import com.fadil.currencyconverter.dto.CurrencyDTO;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.http.MediaType;
import org.springframework.test.web.client.MockRestServiceServer;
import org.springframework.web.client.RestClient;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.springframework.test.web.client.match.MockRestRequestMatchers.*;
import static org.springframework.test.web.client.response.MockRestResponseCreators.*;

public class FrankfurterClientCurrencyTest {

    private FrankfurterClient frankfurterClient;
    private MockRestServiceServer mockServer;

    @BeforeEach
    void setUp() {

        RestClient.Builder builder = RestClient.builder()
                .baseUrl("http://test");

        mockServer = MockRestServiceServer
                .bindTo(builder)
                .build();

        frankfurterClient = new FrankfurterClient(builder.build());
    }

    @Test
    void shouldReturnCurrenciesSuccessfully() {

        // Arrange
        String jsonResponse = """
                [
                    {
                        "iso_code": "EUR",
                        "name": "Euro",
                        "symbol": "€"
                    },
                    {
                        "iso_code": "USD",
                        "name": "United States Dollar",
                        "symbol": "$"
                    }
                ]
                """;

        mockServer.expect(requestTo("http://test/currencies"))
                .andExpect(method(org.springframework.http.HttpMethod.GET))
                .andRespond(withSuccess(
                        jsonResponse,
                        MediaType.APPLICATION_JSON));

        // Act
        List<CurrencyDTO> currencies =
                frankfurterClient.getCurrencies();

        // Assert
        assertNotNull(currencies);
        assertEquals(2, currencies.size());

        assertEquals("EUR", currencies.get(0).getIsoCode());
        assertEquals("Euro", currencies.get(0).getName());
        assertEquals("€", currencies.get(0).getSymbol());

        assertEquals("USD", currencies.get(1).getIsoCode());
        assertEquals("United States Dollar", currencies.get(1).getName());
        assertEquals("$", currencies.get(1).getSymbol());

        mockServer.verify();
    }

}
