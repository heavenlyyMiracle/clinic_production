package uz.dentalclinic.bot.doctor_panel;

import org.telegram.telegrambots.client.okhttp.OkHttpTelegramClient;
import org.telegram.telegrambots.meta.api.methods.send.SendMessage;
import org.telegram.telegrambots.meta.api.objects.message.Message;
import uz.dentalclinic.entity.Doctor;
import uz.dentalclinic.service.DoctorService;
import uz.dentalclinic.utils.AppConfig;
import uz.dentalclinic.utils.DoctorUtil;

import java.util.HashMap;
import java.util.Map;

public class DoctorHandler {

    private final LoginHandler loginHandler = new LoginHandler(new OkHttpTelegramClient(AppConfig.getTelegramBotToken()));
    private final DoctorService doctorService = DoctorService.getInstance();
    private final DoctorPhotoService photoService = new DoctorPhotoService(new OkHttpTelegramClient(AppConfig.getTelegramBotToken()));
    private final DoctorInfo doctorInfo = new DoctorInfo(photoService);


    public SendMessage handle(Message message) {
        long chatId = message.getChatId();

        boolean isClinicPersonnel = doctorService.isClinicPersonnel(chatId);

        if (isClinicPersonnel) {
            return doctorInfo.handle(message);

        } else {
            return loginHandler.handle(message);
        }

    }



}