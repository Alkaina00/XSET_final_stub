package com.example.demo;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;
import java.util.HashMap;
import java.util.concurrent.TimeUnit;

@RestController
public class StubController {

    // Mock данные для курсов валют
    private final Map<String, Map<String, Object>> currencyData = Map.of(
            "1", Map.of("code", "USD", "name", "US Dollar", "rate", 1.0),
            "2", Map.of("code", "EUR", "name", "Euro", "rate", 0.85),
            "3", Map.of("code", "GBP", "name", "British Pound", "rate", 0.75)
    );

    @PostMapping("/buy")
    public ResponseEntity<?> handleBuyRequest(@RequestBody BuyRequest request) {
        // Просто возвращаем успешный ответ с данными из запроса
        Map<String, Object> response = new HashMap<>();
        response.put("transactionId", "txn_" + System.currentTimeMillis());
        response.put("status", "completed");
        response.put("currency", request.getBuyCurrencyCode());
        response.put("amount", request.getAmount());

        return ResponseEntity.ok(response);
    }

    @GetMapping("/info/{currencyCode}")
    public ResponseEntity<?> getCurrencyInfo(@PathVariable String currencyCode) {
        // Проверяем наличие валюты в mock данных
        if (currencyData.containsKey(currencyCode)) {
            return ResponseEntity.ok(currencyData.get(currencyCode));
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    // Внутренний класс для десериализации JSON запроса
    public static class BuyRequest {
        private String buyCurrencyCode;
        private double amount;

        // Геттеры и сеттеры
        public String getBuyCurrencyCode() {
            return buyCurrencyCode;
        }

        public void setBuyCurrencyCode(String buyCurrencyCode) {
            this.buyCurrencyCode = buyCurrencyCode;
        }

        public double getAmount() {
            return amount;
        }

        public void setAmount(double amount) {
            this.amount = amount;
        }
    }
}
