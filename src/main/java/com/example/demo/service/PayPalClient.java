package com.example.demo.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import org.springframework.http.HttpHeaders;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class PayPalClient {


    @Value("${paypal.client-id}")
    private String clientId;

    @Value("${paypal.secret}")
    private String secret;


    private final RestTemplate restTemplate = new RestTemplate();


    public String captureOrder(String providerTransactionId) {

        String token = getAccessToken();
        HttpHeaders headers = new HttpHeaders();
        headers.setBearerAuth(token);
        headers.setContentType(MediaType.APPLICATION_JSON);

        HttpEntity<String> request = new HttpEntity<>("{}",headers);

        ResponseEntity<Map> response = restTemplate.postForEntity(
                "https://api-m.sandbox.paypal.com/v2/checkout/orders/" + providerTransactionId + "/capture",
                request,
                Map.class);
        String status = response.getBody().get("status").toString();


        if (!"COMPLETED".equals(status)) {
            throw new RuntimeException("Payment not completed");
        }

        return status;

    }


    public String getAccessToken() {

        HttpHeaders headers = new HttpHeaders();
        headers.setBasicAuth(clientId, secret);
        headers.setContentType(MediaType.APPLICATION_FORM_URLENCODED);

        HttpEntity<String> request = new HttpEntity<>("grant_type=client_credentials", headers);

        ResponseEntity<Map> response = restTemplate.postForEntity(
                "https://api-m.sandbox.paypal.com/v1/oauth2/token",
                request,
                Map.class
        );

        return response.getBody().get("access_token").toString();

    }

    public Map  createOrder(BigDecimal amount) {

        String token = getAccessToken();

        HttpHeaders headers = new HttpHeaders();
        headers.setBearerAuth(token);
        headers.setContentType(MediaType.APPLICATION_JSON);

        Map<String, Object> body = new HashMap<>();

        body.put("intent", "CAPTURE");

        Map<String, Object> amountMap = new HashMap<>();
        amountMap.put("currency_code", "USD");
        amountMap.put("value", amount.setScale(2, RoundingMode.HALF_UP).toString());

        Map<String, Object> purchaseUnit = new HashMap<>();
        purchaseUnit.put("amount", amountMap);

        body.put("purchase_units", List.of(purchaseUnit));

        Map<String, Object> applicationContext = new HashMap<>();
        applicationContext.put("return_url", "http://localhost:8080/api/payments/success");
        applicationContext.put("cancel_url", "http://localhost:8080/api/payments/cancel");

        body.put("application_context", applicationContext);

        HttpEntity<Map<String, Object>> request = new HttpEntity<>(body, headers);

        ResponseEntity<Map> response = restTemplate.postForEntity(
                "https://api-m.sandbox.paypal.com/v2/checkout/orders",
                request,
                Map.class
        );

        Map<String, Object> responseBody = response.getBody();

        // 🔥 ВАЖНО: забираем ORDER ID (это главное в PayPal)
        String orderId = (String) responseBody.get("id");

        // (опционально) лог
        System.out.println("PAYPAL ORDER ID: " + orderId);

        return responseBody;
    }
}
