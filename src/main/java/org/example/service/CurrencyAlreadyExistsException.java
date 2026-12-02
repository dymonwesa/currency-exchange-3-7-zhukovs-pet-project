package org.example.service;

public class CurrencyAlreadyExistsException extends RuntimeException {
    public CurrencyAlreadyExistsException(String currencyAlreadyExists) {
        super(currencyAlreadyExists);
    }
}
