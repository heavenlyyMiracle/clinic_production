package uz.dentalclinic.bot;

import org.telegram.telegrambots.meta.api.methods.updatingmessages.EditMessageText;
import org.telegram.telegrambots.meta.api.objects.message.Message;
import uz.dentalclinic.bot.doctor_panel.DoctorCallbackHandler;
import uz.dentalclinic.bot.doctor_panel.DoctorHandler;
import uz.dentalclinic.bot.owner_panel.OwnerCallbackHandler;
import uz.dentalclinic.bot.owner_panel.OwnerHandler;
import uz.dentalclinic.utils.AppConfig;
import org.telegram.telegrambots.longpolling.util.DefaultLongPollingUpdateConsumer;
import org.telegram.telegrambots.meta.api.methods.send.SendMessage;
import org.telegram.telegrambots.meta.api.objects.Update;
import org.telegram.telegrambots.meta.exceptions.TelegramApiException;
import org.telegram.telegrambots.meta.generics.TelegramClient;


public class ClinicBot extends DefaultLongPollingUpdateConsumer {

    private final TelegramClient telegramClient = AppConfig.getTelegramClient();
    private final OwnerHandler ownerHandler = new OwnerHandler();
    private final long ownerId = AppConfig.getTelegramOwnerId();
    private final OwnerCallbackHandler ownerCallbackHandler = new OwnerCallbackHandler();
    private final DoctorHandler doctorHandler = new DoctorHandler();
    private final DoctorCallbackHandler doctorCallbackHandler = new DoctorCallbackHandler();

    @Override
    public void consume(Update update) {

        if (update.hasMessage()) {

            if (update.getMessage().getChatId() == AppConfig.getTelegramOwnerId()) {
                return;
            }

            Message message = update.getMessage();

            SendMessage sendMessage;

            if (message.getChatId() != ownerId) {
                sendMessage = doctorHandler.handle(message);
            } else {
                sendMessage = ownerHandler.handle(message);
            }

            if (sendMessage != null) {
                sendMessage(sendMessage);
            }
        }

        else if (update.hasCallbackQuery()) {

            if (update.getCallbackQuery().getMessage().getChatId() == ownerId) {

                SendMessage sendMessage =
                        ownerCallbackHandler.handleCallback(
                                update.getCallbackQuery()
                        );

                if (sendMessage != null) {
                    sendMessage(sendMessage);
                }
            }
            else {
                EditMessageText editMessageText = doctorCallbackHandler.handleCallback(update.getCallbackQuery());
                if (editMessageText != null) {
                    editMessage(editMessageText);
                }
                else {
                    Long chatId = update.getCallbackQuery().getMessage().getChatId();
                    sendMessage(
                            SendMessage.builder()
                                    .chatId(chatId)
                                    .text("Doktor topilmadi, yoki ariza allaqachon qabul qilingan")
                                    .build()
                    );
                }
            }
        }
    }

    public void sendMessage(SendMessage message) {
        try {
            telegramClient.execute(message);
        } catch (TelegramApiException e) {
            throw new RuntimeException(e);
        }
    }

    public void editMessage(EditMessageText editMessageText) {
        try {
            telegramClient.execute(editMessageText);
        } catch (TelegramApiException e) {}
    }


}