package uz.dentalclinic.bot.owner_panel;

import org.telegram.telegrambots.meta.api.methods.send.SendMessage;
import org.telegram.telegrambots.meta.api.objects.CallbackQuery;
import org.telegram.telegrambots.meta.api.objects.message.Message;
import uz.dentalclinic.dao.AppointmentLogDAO;
import uz.dentalclinic.entity.AppointmentLog;
import uz.dentalclinic.entity.Doctor;
import uz.dentalclinic.service.AppointmentLogService;
import uz.dentalclinic.service.DoctorService;
import uz.dentalclinic.service.GeneratedCodeService;
import uz.dentalclinic.utils.OwnerUtil;

import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;
import java.util.Optional;

public class DoctorConfiguration {

    private final DoctorService doctorService = DoctorService.getInstance();
    private final GeneratedCodeService generatedCodeService = new GeneratedCodeService();
    private final AppointmentLogService appointmentLogService = new AppointmentLogService();

    public SendMessage handleDoctorCallback(CallbackQuery callbackQuery) {

        String data = callbackQuery.getData();
        Long chatId = callbackQuery.getMessage().getChatId();
        long id = Long.parseLong(data.substring(data.indexOf(":") + 1));
        SendMessage sendMessage = null;

        if (data.startsWith("doctor_delete")) {
            boolean isDeleted = deleteDoctor(id);
            if (isDeleted) {
                sendMessage = SendMessage.builder()
                        .chatId(chatId)
                        .text("Doktor o'chirildi")
                        .build();

            } else {
                sendMessage = SendMessage.builder()
                        .chatId(chatId)
                        .text("Doktor topilmadi")
                        .build();
            }
        } else if (data.startsWith("doctor_get")) {
            sendMessage = getDoctorInfo(callbackQuery);
        }

        return sendMessage;
    }

    public boolean deleteDoctor(long id) {

        return doctorService.delete(id);
    }

    public SendMessage menu(Message message) {

        Long chatId = message.getChatId();

        return SendMessage.builder()
                .chatId(chatId)
                .text("Do'ktorlar bo'limi")
                .replyMarkup(OwnerUtil.createDoctorKeyboard())
                .build();

    }

    public SendMessage deleteFromList(Message message) {
        Long chatId = message.getChatId();
        List<Doctor> allDoctors = doctorService.getAllDoctors();
        if (allDoctors.isEmpty()) {
            return SendMessage.builder()
                    .chatId(chatId)
                    .text("Doktorlar topilmadi")
                    .build();
        }

        return SendMessage.builder()
                .chatId(chatId)
                .text("Qaysi doktorni o'chirishni tanlang")
                .replyMarkup(OwnerUtil.createDoctorDeleteKeyboard(allDoctors))
                .build();
    }

    public SendMessage create(Message message) {

        String createDoctorCode = generatedCodeService.getCreateDoctorCode();
        Long chatId = message.getChatId();

        return SendMessage.builder()
                .text(createDoctorCode)
                .chatId(chatId)
                .build();

    }


    public SendMessage doctorList(Message message) {
        Long chatId = message.getChatId();
        List<Doctor> allDoctors = doctorService.getAllDoctors();

        if (allDoctors.isEmpty()) {
            return SendMessage
                    .builder()
                    .chatId(chatId)
                    .text("Doktorlar topilmadi")
                    .build();
        }

        return SendMessage
                .builder()
                .chatId(chatId)
                .text("Hamma do'ktorlar ro'yhati")
                .replyMarkup(OwnerUtil.createDoctorsKeyboard(allDoctors))
                .build();

    }

    public SendMessage getDoctorInfo(CallbackQuery message) {
        Long chatId = message.getMessage().getChatId();
        String text = message.getData();
        long id = Integer.parseInt(text.substring(text.indexOf(":") + 1));

        Optional<Doctor> optionalDoctor = doctorService.getDoctor(id);

        if (optionalDoctor.isEmpty()) {
            return SendMessage
                    .builder()
                    .chatId(chatId)
                    .text("Do'ktor topilmadi")
                    .build();
        }

        Doctor doctor = optionalDoctor.get();

        String textMessage = """
        👨‍⚕️ <b>%s</b>
        
        🩺 <b>Mutaxassisligi:</b> %s
        💼 <b>Tajriba:</b> %d yil
        📋 <b>Qabul qilingan bemorlar:</b> %d ta
        
        ──────────────────
        """.formatted(
                doctor.getFullName_uz(),
                doctor.getSpecialization_uz(),
                doctor.getExperienceYears(),
                appointmentLogService.countAcceptedAppointments(doctor.getId())


        );

        return SendMessage.builder()
                .chatId(chatId)
                .text(textMessage)
                .parseMode("HTML")
                .build();
    }
}