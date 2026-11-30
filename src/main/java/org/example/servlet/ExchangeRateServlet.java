package org.example.servlet;

import com.google.gson.Gson;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.example.dao.CurrencyDAO;
import org.example.dao.ExchangeRateDAO;
import org.example.util.ApiMessages;
import org.example.util.ApiResponseUtil;

import java.io.IOException;

@WebServlet(urlPatterns = {
        "/exchangeRate/*",
        "/exchangeRates"
})
public class ExchangeRateServlet extends HttpServlet {
    private static final ExchangeRateServlet INSTANCE = new ExchangeRateServlet();


    private final CurrencyDAO currencyDAO = CurrencyDAO.getInstance();
    private final ApiResponseUtil apiResponseUtil = ApiResponseUtil.getInstance();
    private final ExchangeRateDAO exchangeRateDAO = ExchangeRateDAO.getInstance();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.setCharacterEncoding("UTF-8");
        resp.setCharacterEncoding("UTF-8");
        resp.setContentType("application/json; charset=UTF-8");
        String servletPath = req.getServletPath();
        String pathInfo = req.getPathInfo();
        Gson gson = new Gson();

        if (servletPath.equals("/exchangeRates")) {
            String json = gson.toJson(exchangeRateDAO.findAll());
            apiResponseUtil.sendSuccess(
                    200,
                    json,
                    resp
            );
            return;
        } else if  (servletPath.equals("/exchangeRate")) {
            if (pathInfo == null || !pathInfo.matches("/[a-zA-Z]{6}")) {
                apiResponseUtil.sendError(
                        400,
                        ApiMessages.BAD_REQUEST,
                        resp
                );
                return;
            }
            pathInfo = pathInfo.substring(1);
            String baseCurrencyCode = pathInfo.substring(0, 3);
            String targetCurrencyCode = pathInfo.substring(3, 6);
            String json = gson.toJson(exchangeRateDAO.findByCodes(baseCurrencyCode, targetCurrencyCode));
            apiResponseUtil.sendSuccess(
                    200,
                    json,
                    resp
            );
            return;
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {}
}