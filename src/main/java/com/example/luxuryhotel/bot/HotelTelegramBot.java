package com.example.luxuryhotel.bot;

import com.example.luxuryhotel.entity.Faq;
import com.example.luxuryhotel.entity.Room;
import com.example.luxuryhotel.entity.Reservation;
import com.example.luxuryhotel.repository.FaqRepository;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.telegram.telegrambots.client.okhttp.OkHttpTelegramClient;
import org.telegram.telegrambots.longpolling.interfaces.LongPollingUpdateConsumer;
import org.telegram.telegrambots.longpolling.starter.SpringLongPollingBot;
import org.telegram.telegrambots.longpolling.util.LongPollingSingleThreadUpdateConsumer;
import org.telegram.telegrambots.meta.api.methods.send.SendMessage;
import org.telegram.telegrambots.meta.api.objects.Update;
import org.telegram.telegrambots.meta.exceptions.TelegramApiException;
import org.telegram.telegrambots.meta.generics.TelegramClient;

import java.util.List;

@Component
public class HotelTelegramBot implements SpringLongPollingBot, LongPollingSingleThreadUpdateConsumer {

    private final FaqRepository faqRepository;
    private final TelegramClient telegramClient;
    private final String botToken;

    public HotelTelegramBot(
            FaqRepository faqRepository,
            @Value("${telegram.bot.token}") String botToken) {
        this.faqRepository = faqRepository;
        this.botToken = botToken;
        this.telegramClient = new OkHttpTelegramClient(botToken);
    }

    @Override
    public String getBotToken() {
        return botToken;
    }


    @Override
    public LongPollingUpdateConsumer getUpdatesConsumer() {
        return this;
    }

    @Override
    public void consume(Update update) {
        if (update.hasMessage() && update.getMessage().hasText()) {
            String messageText = update.getMessage().getText().toLowerCase();
            Long chatId = update.getMessage().getChatId();

            List<Faq> faqs = faqRepository.findAll();
            String answer = null;

            for (Faq faq : faqs) {
                if (faq.getQuestionKeyword() != null) {
                    String[] keywords = faq.getQuestionKeyword().toLowerCase().split(",");
                    for (String keyword : keywords) {
                        if (messageText.contains(keyword.trim())) {
                            answer = faq.getAnswer();
                            break;
                        }
                    }
                }
                if (answer != null) break;
            }

            if (answer == null) {
                answer = "Bağışlayın, bu barədə məlumatım yoxdur. Zəhmət olmasa nömrəmizlə əlaqə saxlayın: +994 51 598 54 44";
            }

            SendMessage sendMessage = SendMessage.builder()
                    .chatId(chatId.toString())
                    .text(answer)
                    .build();

            try {
                telegramClient.execute(sendMessage);
            } catch (TelegramApiException e) {
                e.printStackTrace();
            }
        }
    }
}