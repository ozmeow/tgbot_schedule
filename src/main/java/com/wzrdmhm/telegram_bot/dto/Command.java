package com.wzrdmhm.telegram_bot.dto;

import org.apache.catalina.util.ParameterMap;

import java.util.HashMap;
import java.util.Map;

public class Command {
    private CommandType type;
    private Map<String, String> parameters;

    public Command(CommandType type) {
        this.type = type;
        this.parameters = new HashMap<>();
    }

    public CommandType getType() {
        return getType();
    }

    public Map<String, String> getParameters() {
        return parameters;
    }

    public void addParameters(String key, String value) {
        parameters.put(key, value);
    }
}
