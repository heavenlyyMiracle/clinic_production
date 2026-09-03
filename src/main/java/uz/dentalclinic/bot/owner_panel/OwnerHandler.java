package uz.dentalclinic.bot.owner_panel;

import org.telegram.telegrambots.meta.api.methods.send.SendMessage;
import org.telegram.telegrambots.meta.api.objects.message.Message;
import uz.dentalclinic.utils.OwnerUtil;

public class OwnerHandler {

    private final ServiceConfiguration serviceHandler = ServiceConfiguration.getInstance();
    private final DoctorConfiguration doctorHandler = new  DoctorConfiguration();
    private final MonitoringHandler monitoringHandler = new MonitoringHandler();


    public SendMessage handle(Message message) {

        Long chatId = message.getChatId();
        String text = message.getText();

        if (serviceHandler.isProcessingCreate(chatId)) {
            return serviceHandler.handleCreate(message);
        }


        if (serviceHandler.isProcessingUpdate(chatId)) {
            return serviceHandler.handleUpdate(message);
        }


        return switch (text) {

            case "/start" -> SendMessage.builder()
                    .chatId(chatId)
                    .text("Hush kelibsiz")
                    .replyMarkup(OwnerUtil.createOwnerKeyboard())
                    .build();

            case "Monitoring" ->
                    monitoringHandler.menu(message);

            case "Servis" ->
                    serviceHandler.menu(message);

            case "Servis yaratish" ->
                    serviceHandler.create(message);

            case "Servisni o'zgartirish" ->
                    serviceHandler.updateFromList(message);

            case "Servisni o'chirish" ->
                serviceHandler.deleteService(message);

            case "Do'ktor" ->
                    doctorHandler.menu(message);


            case "Do'ktor qo'shish" ->
                    doctorHandler.create(message);

            case "Do'ktor o'chirish" ->
                    doctorHandler.deleteFromList(message);

            case "Hamma do'ktorlar" ->
                doctorHandler.doctorList(message);



            case "Orqaga" -> SendMessage.builder()
                    .chatId(chatId)
                    .text("Bosh menyu")
                    .replyMarkup(OwnerUtil.createOwnerKeyboard())
                    .build();

            default -> SendMessage.builder()
                    .chatId(chatId)
                    .text("Ushbu so'rovingiz topilmadi")
                    .replyMarkup(OwnerUtil.createOwnerKeyboard())
                    .build();
        };
    }
}