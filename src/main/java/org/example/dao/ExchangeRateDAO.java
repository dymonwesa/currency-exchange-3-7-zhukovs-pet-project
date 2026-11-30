package org.example.dao;

import com.google.gson.Gson;
import org.example.model.Currency;
import org.example.model.ExchangeRate;
import org.example.util.ConnectionManager;

import java.io.PrintWriter;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class ExchangeRateDAO{

    private static final ExchangeRateDAO INSTANCE = new ExchangeRateDAO();
    public static final String FIND_ALL = """
            SELECT
                er.id AS exchange_rate_id,
                bc.id AS base_currency_id,
                bc.fullname AS base_currency_name,
                bc.code AS base_currency_code,
                bc.sign AS base_currency_sign,
                tc.id AS target_currency_id,
                tc.fullname AS target_currency_name,
                tc.code AS target_currency_code,
                tc.sign AS target_currency_sign,
                er.rate
            FROM exchange_rates er
                     JOIN currencies bc
                          ON er.base_currency_id = bc.id
                     JOIN currencies tc
                          ON er.target_currency_id = tc.id;
            """;
    public static final String FIND_EXCHANGE_RATES_BY_CODE = """
            SELECT
                er.id AS exchange_rate_id,
                bc.id AS base_currency_id,
                bc.fullname AS base_currency_name,
                bc.code AS base_currency_code,
                bc.sign AS base_currency_sign,
                tc.id AS target_currency_id,
                tc.fullname AS target_currency_name,
                tc.code AS target_currency_code,
                tc.sign AS target_currency_sign,
                er.rate
            FROM exchange_rates er
                     JOIN currencies bc
                          ON er.base_currency_id = bc.id
                     JOIN currencies tc
                          ON er.target_currency_id = tc.id
            WHERE bc.code = ?
            AND tc.code = ?;
    """;

    public static final String INSERT_EXCHANGE_RATE = """
        INSERT INTO exchange_rates(base_currency_id, target_currency_id, rate)
        VALUES (?, ?, ?);
        """;

    private ExchangeRateDAO() {

    }

    public static ExchangeRateDAO getInstance() {
        return  INSTANCE;
    }

    public List<ExchangeRate> findAll() {
        List<ExchangeRate> exchangeRates = new ArrayList<>();
        try (var connection = ConnectionManager.get();
        var preparedStatement = connection.prepareStatement(FIND_ALL);
        var resultSet = preparedStatement.executeQuery()) {
        while (resultSet.next()) {
            exchangeRates.add(buildExchangeRate(resultSet));
        }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return exchangeRates;
    }
    public Optional<ExchangeRate> findByCodes(String baseCurrencyCode, String targetCurrencyCode) {
        try (var connection = ConnectionManager.get();
        var preparedStatement = connection.prepareStatement(FIND_EXCHANGE_RATES_BY_CODE)){
        preparedStatement.setString(1,baseCurrencyCode);
        preparedStatement.setString(2,targetCurrencyCode);
            try (var resultSet = preparedStatement.executeQuery()) {
                if (resultSet.next()) {
                    return Optional.of(buildExchangeRate(resultSet));
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return Optional.empty();
    }

        private ExchangeRate buildExchangeRate(ResultSet resultSet) throws SQLException {

            Currency baseCurrency = new Currency(
                    resultSet.getInt("base_currency_id"),
                    resultSet.getString("base_currency_code"),
                    resultSet.getString("base_currency_name"),
                    resultSet.getString("base_currency_sign")
            );

            Currency targetCurrency = new Currency(
                    resultSet.getInt("target_currency_id"),
                    resultSet.getString("target_currency_code"),
                    resultSet.getString("target_currency_name"),
                    resultSet.getString("target_currency_sign")
            );

            return new ExchangeRate(
                    resultSet.getInt("exchange_rate_id"),
                    baseCurrency,
                    targetCurrency,
                    resultSet.getBigDecimal("rate")
            );
        }




}


