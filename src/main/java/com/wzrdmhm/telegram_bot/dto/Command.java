package com.wzrdmhm.telegram_bot.dto;

import java.util.HashMap;
import java.util.Map;

public class Command {
    private CommandType type;
    private Map<String, String> parameters;

    public Command(CommandType type) {
        this.type = type;
        this.parameters = new HashMap<>();
    }

    // Геттеры и сеттеры
    public CommandType getType() {
        return type;
    }

    public Map<String, String> getParameters() {
        return parameters;
    }

    public void addParameters(String key, String value) {
        parameters.put(key, value);
    }
}
