package com.wzrdmhm.telegram_bot.dto;

import java.util.HashMap;
import java.util.Map;

public class CommandRequest {
    private Long userId;
    private CommandType command;
    private Map<String, String> parameters;

    public CommandRequest() {
    }

    public CommandRequest(Long userId, CommandType type) {
        this.userId = userId;
        this.command = type;
        this.parameters = new HashMap<>();
    }

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public CommandType getCommand() {
        return command;
    }

    public void setType(CommandType type) {
        this.command = type;
    }

    public Map<String, String> getParameters() {
        return parameters;
    }

    public void setParameters(Map<String, String> parameters) {
        this.parameters = parameters;
    }
    }

