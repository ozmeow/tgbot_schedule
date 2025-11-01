package com.wzrdmhm.telegram_bot.service;

import com.wzrdmhm.telegram_bot.dto.BotResponse;
import com.wzrdmhm.telegram_bot.dto.Command;
import com.wzrdmhm.telegram_bot.dto.CommandRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class BackendService {

    private final String backendUrl = "http://localhost:8080/api";

    @Autowired
    private CommandService commandService;

    @Autowired
    private RestTemplate restTemplate;

    public String sendToBackend(Long userId, String message) {
        try {
            Command command = commandService.parseCommand(message);

            CommandRequest request = new CommandRequest(userId, command.getType());
            request.setParameters(command.getParameters());

            ResponseEntity<BotResponse> response = restTemplate.postForEntity(
                    backendUrl + "/command",
                    request,
                    BotResponse.class
            );

            if (response.getStatusCode().is2xxSuccessful()) {
                return response.getBody().getResponse();
            } else {
                return "❌ Ошибка сервера";
            }
        } catch (Exception e) {
            return "❌ Ошибка: " + e.getMessage();
        }
    }
}
