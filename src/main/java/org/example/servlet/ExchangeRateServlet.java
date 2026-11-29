package org.example.servlet;

import jakarta.servlet.http.HttpServlet;
import org.example.dao.CurrencyDAO;
import org.example.util.ApiResponseUtil;

public class ExchangeRateServlet extends HttpServlet {
    private static final ExchangeRateServlet INSTANCE = new ExchangeRateServlet();


    private final CurrencyDAO currencyDAO = CurrencyDAO.getInstance();
    private final ApiResponseUtil apiResponseUtil = ApiResponseUtil.getInstance();



}