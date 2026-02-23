package service;

import entities.ProfileSms;
import enums.SmsStatus;
import org.telegram.telegrambots.bots.TelegramLongPollingBot;
import org.telegram.telegrambots.meta.api.methods.send.SendMessage;
import org.telegram.telegrambots.meta.api.objects.Message;
import org.telegram.telegrambots.meta.api.objects.Update;
import org.telegram.telegrambots.meta.api.objects.replykeyboard.ReplyKeyboardMarkup;
import org.telegram.telegrambots.meta.api.objects.replykeyboard.buttons.KeyboardButton;
import org.telegram.telegrambots.meta.api.objects.replykeyboard.buttons.KeyboardRow;
import utils.IdUtil;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class BotService extends TelegramLongPollingBot {
    private final ProfileService profileService = new ProfileService();
    private final ProfileSmsService profileSmsService = new ProfileSmsService();
    private final IdUtil idUtil = new IdUtil();
    public BotService(){
        super("8255103215:AAEa7r4QUSMGz78199xS_3M1VkGsdE8zSL4");
    }


    @Override
    public void onUpdateReceived(Update update) {
        Message message = update.getMessage();
        Long chatId = message.getChatId();
        if (update.hasMessage() && message.hasText()){
            if (message.getText().equals("/start")){
                askPhone(chatId);
            }
        }else if (update.hasMessage() && message.hasContact()){
            String phone = message.getContact().getPhoneNumber();
            if (!phone.startsWith("+")){
                phone = "+" + phone;
                phone = normalizePhone(phone);
            }

            send(chatId, "Your phone number has been accepted: " + phone);
            Long profileId = profileService.setChatId(phone, chatId);
            if (profileId == null){
                send(chatId, "Profile not found");
                return;
            }
            String code = generateCode();
            send(chatId, "Your confirmation code is:");
            send(chatId, code);
            profileSmsSave(profileId, code);
        }

    }

    private void profileSmsSave(Long profileId, String code) {

        ProfileSms profileSms = new ProfileSms();
        profileSms.setProfileId(profileId);
        profileSms.setCode(code);
        profileSms.setStatus(SmsStatus.SENT);
        profileSms.setCreatedDateTime();
        profileSms.setId(idUtil.profileSmsIdGenerator());
        profileSmsService.save(profileSms);

    }

    @Override
    public String getBotUsername() {
        return "@bankingSystemRegisterBot";
    }

    private void askPhone(Long chatId) {
        KeyboardButton button = new KeyboardButton("📱 Share your contact");
        button.setRequestContact(true);
        KeyboardRow row = new KeyboardRow();
        row.add(button);

        List<KeyboardRow> keyBoardList = new ArrayList<>();
        keyBoardList.add(row);

        ReplyKeyboardMarkup keyboardMarkup = new ReplyKeyboardMarkup();
        keyboardMarkup.setResizeKeyboard(true);
        keyboardMarkup.setOneTimeKeyboard(true);
        keyboardMarkup.setKeyboard(keyBoardList);

        SendMessage sm = new SendMessage();
        sm.setChatId(chatId);
        sm.setText("Enter your phone:");
        sm.setReplyMarkup(keyboardMarkup);

        try {
            execute(sm);
        }catch (Exception e){
            e.printStackTrace();
        }
    }

    private void send(Long chatId, String text){
        SendMessage sm = new SendMessage();
        sm.setChatId(chatId.toString());
        sm.setText(text);
        try {
            execute(sm);
        }catch (Exception e){
            e.printStackTrace();
        }
    }

    private String generateCode(){
        Random random = new Random();
        return String.valueOf(random.nextInt(100000, 999999));
    }

    private String normalizePhone(String phone){
        return phone.trim().replaceAll("\\s+", "");
    }

}