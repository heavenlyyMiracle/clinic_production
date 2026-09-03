package uz.dentalclinic.bot.owner_panel;


import org.telegram.telegrambots.meta.api.methods.send.SendMessage;
import org.telegram.telegrambots.meta.api.objects.CallbackQuery;
import org.telegram.telegrambots.meta.api.objects.message.Message;
import uz.dentalclinic.service.AppointmentService;
import uz.dentalclinic.utils.OwnerUtil;

public class MonitoringHandler {
    private final AppointmentService appointmentService = new AppointmentService();


    public SendMessage menu(Message message) {

        return SendMessage.builder()
                .chatId(message.getChatId())
                .text("Monitoring statistikani ko'rish uchun davrni tanlang:")
                .replyMarkup(OwnerUtil.createMonitoringKeyboard())
                .build();
    }

    public SendMessage getMonitoring(CallbackQuery callbackQuery) {

        String data = callbackQuery.getData();

        Long chatId = callbackQuery.getMessage().getChatId();

        String period = data.substring(data.indexOf(":") + 1);

        String monitoringStats = appointmentService.getStatistics(period);

        return SendMessage.builder()
                .text(monitoringStats)
                .replyMarkup(OwnerUtil.createOwnerKeyboard())
                .chatId(chatId)
                .build();

    }


}