package org.example.util;

public final class ApiMessages {

        private ApiMessages() {
        }

        public static final String UNIQUE_ERROR = "Произошла ошибка.";
        public static final String BAD_REQUEST = "Неверный запрос.";
        public static final String INCORRECT_CODE_FORMAT = "Неверно введён код валюты.";
        public static final String RESOURCE_NOT_FOUND = "Ресурс не найден.";
        public static final String INCORRECT_PATH = "Неверный путь.";
        public static final String CURRENCY_NOT_FOUND = "Валюта не найдена.";
        public static final String CURRENCY_ALREADY_EXISTS = "Валюта с таким кодом уже существует.";
        public static final String EXCHANGE_RATE_NOT_FOUND =  "Обменный курс не найден.";
        public static final String SERVER_ERROR =  "Внутренняя ошибка сервера.";

}
