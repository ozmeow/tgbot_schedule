package com.wzrdmhm.telegram_bot.bot;

import com.wzrdmhm.telegram_bot.service.BackendService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.telegram.telegrambots.bots.TelegramLongPollingBot;
import org.telegram.telegrambots.meta.api.methods.send.SendMessage;
import org.telegram.telegrambots.meta.api.objects.Update;
import org.telegram.telegrambots.meta.exceptions.TelegramApiException;

@Component
public class UniversityBot extends TelegramLongPollingBot {

    @Autowired
    private BackendService backendService;

    @Override
    public String getBotUsername() {
        return "raspisanie_inggu_bot";
    }

    @Override
    public String getBotToken() {
        return "8436353483:AAH_f0Ac-kSgXl4-MXtjUrBb4ZIQ25MOzos";
    }

    @Override
    public void onUpdateReceived(Update update) {
        if (update.hasMessage() && update.getMessage().hasText()) {
            String text = update.getMessage().getText();
            Long chatId = update.getMessage().getChatId();

            System.out.println("\uD83D\uDCE8 Получено сообщение: " + text + " от " + chatId);

            String backendResponse = backendService.sendToBackend(chatId, text);

            sendMessage(chatId, backendResponse);
        }
    }

    public void sendMessage(Long chatId, String text) {
        SendMessage message = new SendMessage();
        message.setChatId(chatId.toString());
        message.setText(text);

        try {
            execute(message);
            System.out.println("✅ Отправлен ответ пользователю " + chatId);
        } catch (TelegramApiException e) {
            System.out.println("❌ Ошибка отправки сообщения: " + e.getMessage());
        }
    }
}
