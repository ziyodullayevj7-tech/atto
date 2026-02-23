package org.example;

import org.telegram.telegrambots.meta.TelegramBotsApi;
import org.telegram.telegrambots.meta.exceptions.TelegramApiException;
import org.telegram.telegrambots.updatesreceivers.DefaultBotSession;
import service.BotService;
import ui.AuthUi;

public class Main {
     static void main(String[] args) {
        try {
            TelegramBotsApi api = new TelegramBotsApi(DefaultBotSession.class);
            api.registerBot(new BotService());
        }catch (TelegramApiException e){
            throw new RuntimeException(e);
        }
        AuthUi ui = new AuthUi();
        ui.run();
    }
}
