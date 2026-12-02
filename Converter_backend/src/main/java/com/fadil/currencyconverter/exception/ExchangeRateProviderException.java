package com.fadil.currencyconverter.exception;

public class ExchangeRateProviderException extends RuntimeException{

    public ExchangeRateProviderException(String message, Throwable cause){
        super(message, cause);
    }
}
