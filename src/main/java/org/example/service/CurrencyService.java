
package org.example.service;

import org.example.dao.CurrencyDAO;
import org.example.model.Currency;
import org.example.util.ApiMessages;

import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

public class CurrencyService {

    private static final CurrencyService INSTANCE = new CurrencyService();

    private final CurrencyDAO currencyDAO = CurrencyDAO.getInstance();

    private CurrencyService() {
    }

    // POST /currencies
    public Currency create(Currency currency) {

        if (currency == null ||
                currency.getCode() == null ||
                !currency.getCode().matches("[A-Za-z]{3}")) {

            throw new IllegalArgumentException(
                    ApiMessages.INCORRECT_CODE_FORMAT
            );
        }

        try {
            return currencyDAO.save(currency);

        } catch (SQLException e) {

            if ("23505".equals(e.getSQLState())) {
                throw new CurrencyAlreadyExistsException(
                        ApiMessages.CURRENCY_ALREADY_EXISTS
                );
            }

            throw new RuntimeException(
                    "Database error while saving currency.",
                    e
            );
        }
    }

    // GET /currencies
    public List<Currency> findAll() {
        return currencyDAO.findAll();
    }

    // GET /currency/{code}
    public Currency findByCode(String code) {

        if (code == null || !code.matches("[A-Za-z]{3}")) {
            throw new IllegalArgumentException(
                    ApiMessages.BAD_REQUEST
            );
        }

        Optional<Currency> currency = currencyDAO.findByCode(code);

        return currency.orElseThrow(() ->
                new CurrencyNotFoundException(
                        ApiMessages.CURRENCY_NOT_FOUND
                )
        );
    }

    public static CurrencyService getInstance() {
        return INSTANCE;
    }
}
