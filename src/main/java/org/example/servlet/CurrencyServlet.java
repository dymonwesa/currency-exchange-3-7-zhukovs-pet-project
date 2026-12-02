
package org.example.servlet;

import com.google.gson.Gson;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import org.example.model.Currency;
import org.example.service.CurrencyAlreadyExistsException;
import org.example.service.CurrencyNotFoundException;
import org.example.service.CurrencyService;
import org.example.util.ApiMessages;
import org.example.util.ApiResponseUtil;

import java.io.IOException;
import java.util.List;

@WebServlet(urlPatterns = {
        "/currency/*",
        "/currencies"
})
public class CurrencyServlet extends HttpServlet {

    private final CurrencyService currencyService =
            CurrencyService.getInstance();

    private final ApiResponseUtil apiResponseUtil =
            ApiResponseUtil.getInstance();

    private final Gson gson = new Gson();

    // GET /currencies
    // GET /currency/EUR
    @Override
    protected void doGet(
            HttpServletRequest req,
            HttpServletResponse resp
    ) throws ServletException, IOException {

        resp.setCharacterEncoding("UTF-8");
        resp.setContentType("application/json; charset=UTF-8");

        String servletPath = req.getServletPath();

        try {

            if (servletPath.equals("/currencies")) {

                List<Currency> currencies = currencyService.findAll();

                String json = gson.toJson(currencies);

                apiResponseUtil.sendSuccess(
                        200,
                        json,
                        resp
                );

                return;
            }

            if (servletPath.equals("/currency")) {

                String pathInfo = req.getPathInfo();

                String code = null;

                if (pathInfo != null && pathInfo.startsWith("/")) {
                    code = pathInfo.substring(1);
                }

                Currency currency = currencyService.findByCode(code);

                String json = gson.toJson(currency);

                apiResponseUtil.sendSuccess(
                        200,
                        json,
                        resp
                );

                return;
            }

            apiResponseUtil.sendError(
                    404,
                    ApiMessages.RESOURCE_NOT_FOUND,
                    resp
            );

        } catch (CurrencyNotFoundException e) {

            apiResponseUtil.sendError(
                    404,
                    e.getMessage(),
                    resp
            );

        } catch (IllegalArgumentException e) {

            apiResponseUtil.sendError(
                    400,
                    e.getMessage(),
                    resp
            );

        } catch (RuntimeException e) {

            apiResponseUtil.sendError(
                    500,
                    "Внутренняя ошибка сервера.",
                    resp
            );
        }
    }

    // POST /currencies
    @Override
    protected void doPost(
            HttpServletRequest req,
            HttpServletResponse resp
    ) throws ServletException, IOException {

        req.setCharacterEncoding("UTF-8");
        resp.setCharacterEncoding("UTF-8");
        resp.setContentType("application/json; charset=UTF-8");

        if (!req.getServletPath().equals("/currencies")) {

            apiResponseUtil.sendError(
                    404,
                    ApiMessages.INCORRECT_PATH,
                    resp
            );

            return;
        }

        String name = req.getParameter("name");
        String code = req.getParameter("code");
        String sign = req.getParameter("sign");

        if (name == null || code == null || sign == null
                || name.isBlank()
                || code.isBlank()
                || sign.isBlank()) {

            apiResponseUtil.sendError(
                    400,
                    ApiMessages.BAD_REQUEST,
                    resp
            );

            return;
        }

        Currency currency = new Currency(
                0,
                code,
                name,
                sign
        );

        try {

            Currency result = currencyService.create(currency);

            String json = gson.toJson(result);

            apiResponseUtil.sendSuccess(
                    201,
                    json,
                    resp
            );

        } catch (CurrencyAlreadyExistsException e) {

            apiResponseUtil.sendError(
                    409,
                    e.getMessage(),
                    resp
            );

        } catch (IllegalArgumentException e) {

            apiResponseUtil.sendError(
                    400,
                    e.getMessage(),
                    resp
            );

        } catch (RuntimeException e) {

            apiResponseUtil.sendError(
                    500,
                    "Внутренняя ошибка сервера.",
                    resp
            );
        }
    }
}
