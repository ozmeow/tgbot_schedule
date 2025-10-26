package com.wzrdmhm.telegram_bot.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpEntity;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.http.HttpHeaders;

import java.util.HashMap;
import java.util.Map;

@Service
public class BackendService {

    private final String backendUrl = "http://localhost:8080/api";

    @Autowired
    private RestTemplate restTemplate;

    public String sendToBackend(Long userId, String message) {
        try {
            Map<String, Object> requestData = new HashMap<>();
            requestData.put("userId", userId);
            requestData.put("message", message);

            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_JSON);

            HttpEntity<Map<String, Object>> request = new HttpEntity<>(requestData, headers);

            ResponseEntity<Map> response = restTemplate.postForEntity(
                    backendUrl + "/schedule", request, Map.class);

            if (response.getStatusCode().is2xxSuccessful()) {
                Map<String, Object> responseBody = response.getBody();
                return (String) responseBody.get("response");
            } else {
                return "❌ Ошибка соединения с сервером";
            }
        } catch (Exception e) {
            return "❌ Не удалось соединиться с сервером: " + e.getMessage();
        }
    }
}
