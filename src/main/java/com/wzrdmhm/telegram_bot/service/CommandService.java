package com.wzrdmhm.telegram_bot.service;

import com.wzrdmhm.telegram_bot.dto.Command;
import com.wzrdmhm.telegram_bot.dto.CommandType;
import org.springframework.stereotype.Service;

@Service
public class CommandService {

    public Command parseCommand(String text) {
        String lowerText = text.toLowerCase().trim();

        if (lowerText.startsWith("/start") || lowerText.startsWith("start")) {
            return new Command(CommandType.START);
        } else if (lowerText.startsWith("/help") || lowerText.startsWith("помощь")) {
            return new Command(CommandType.HELP);
        } else if (lowerText.startsWith("/today") || lowerText.startsWith("сегодня") ||
                lowerText.startsWith("расписание сегодня")) {
            Command command = new Command(CommandType.TODAY_SCHEDULE);
            command.addParameters("date", "today");
            return command;
        } else if (lowerText.startsWith("/tomorrow") || lowerText.startsWith("завтра") ||
                lowerText.startsWith("расписание завтра")) {
            Command command = new Command(CommandType.TOMORROW_SCHEDULE);
            command.addParameters("date", "tomorrow");
            return command;
        } else if (lowerText.startsWith("/schedule") || lowerText.startsWith("расписание")) {
            return new Command(CommandType.WEEK_SCHEDULE);
        } else if (lowerText.startsWith("/setgroup")) {
            String groupName = text.replace("/setgroup", "").trim();
            Command command = new Command(CommandType.SET_GROUP);
            command.addParameters("groupName", groupName);
            return command;
        } else {
            return new Command(CommandType.UNKNOWN);
        }
    }
}
