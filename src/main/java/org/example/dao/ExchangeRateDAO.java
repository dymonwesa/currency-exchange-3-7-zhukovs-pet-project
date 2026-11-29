package org.example.dao;

import org.example.model.ExchangeRate;
import org.example.util.ConnectionManager;

import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

public class ExchangeRateDAO{

    private static final ExchangeRateDAO INSTANCE = new ExchangeRateDAO();
    private ExchangeRateDAO() {

    }

    public static ExchangeRateDAO getInstance() {
        return  INSTANCE;
    }

    private List<ExchangeRate> findAll() {
        try (var connection = ConnectionManager.get();
        var resultSet = connection.prepareStatement() {



        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return List.of();
    }



}


