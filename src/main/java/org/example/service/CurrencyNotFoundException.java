package org.example.service;

public class CurrencyNotFoundException extends RuntimeException {
    public CurrencyNotFoundException(String currencyNotFound) {
        super(currencyNotFound);
    }
}
