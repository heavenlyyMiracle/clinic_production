package uz.dentalclinic.bot.doctor_panel;

import org.telegram.telegrambots.meta.api.methods.ParseMode;
import org.telegram.telegrambots.meta.api.methods.send.SendMessage;
import org.telegram.telegrambots.meta.api.objects.Document;
import org.telegram.telegrambots.meta.api.objects.message.Message;
import org.telegram.telegrambots.meta.api.objects.photo.PhotoSize;
import uz.dentalclinic.dao.AppointmentLogDAO;
import uz.dentalclinic.entity.Doctor;
import uz.dentalclinic.enums.DoctorState;
import uz.dentalclinic.enums.MenuState;
import uz.dentalclinic.service.AppointmentLogService;
import uz.dentalclinic.service.DoctorService;
import uz.dentalclinic.utils.DoctorUtil;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

public class DoctorInfo {

    private final DoctorService doctorService = DoctorService.getInstance();
    private final DoctorPhotoService photoService;
    private final Map<Long, Doctor> doctorUpdMap = new HashMap<>();
    private final Map<Long, MenuState> menuStateMap = new HashMap<>();
    private final AppointmentLogService appointmentLogService = new AppointmentLogService();
    public DoctorInfo(DoctorPhotoService photoService) {
        this.photoService = photoService;
    }


    public SendMessage handle(Message message) {
        Long chatId = message.getChatId();
        String text = message.getText();

        if (text == null && !isProcessingUpd(chatId)) {
            return null;
        }

        if (isProcessingUpd(chatId)) {
            Doctor doctor = doctorUpdMap.get(chatId);
            if (doctor.getState() == DoctorState.PHOTO) {
                if (text != null && !text.isEmpty()) {
                    return SendMessage.builder()
                            .chatId(chatId)
                            .text("❌ Iltimos, rasm yuboring (fayl yoki surat).")
                            .replyMarkup(DoctorUtil.getEditProfileMenu())
                            .build();
                }

                String fileId = null;
                if (message.hasPhoto()) {
                    PhotoSize photo = message.getPhoto().get(message.getPhoto().size() - 1);
                    fileId = photo.getFileId();
                } else if (message.hasDocument()) {
                    Document document = message.getDocument();
                    String mimeType = document.getMimeType();
                    if (mimeType != null && mimeType.startsWith("image/")) {
                        fileId = document.getFileId();
                    } else {
                        return SendMessage.builder()
                                .chatId(chatId)
                                .text("❌ Iltimos, rasm fayli yuboring (jpg, png va h.k.)")
                                .replyMarkup(DoctorUtil.getEditProfileMenu())
                                .build();
                    }
                }

                if (fileId == null) {
                    return SendMessage.builder()
                            .chatId(chatId)
                            .text("❌ Rasm topilmadi. Iltimos, rasm yuboring.")
                            .replyMarkup(DoctorUtil.getEditProfileMenu())
                            .build();
                }

                try {
                    String photoUrl = photoService.savePhoto(fileId, chatId);
                    doctor.setPhotoUrl(photoUrl);
                    doctorService.update(doctor);
                    doctorUpdMap.remove(chatId);
                    menuStateMap.put(chatId, MenuState.EDIT_PROFILE);
                    return SendMessage.builder()
                            .chatId(chatId)
                            .text("✅ Fotografiyangiz o'zgartirildi!")
                            .replyMarkup(DoctorUtil.getEditProfileMenu())
                            .build();
                } catch (Exception e) {
                    e.printStackTrace();
                    return SendMessage.builder()
                            .chatId(chatId)
                            .text("❌ Fotografiya o'zgarmadi, iltimos qayta urunib ko'ring.\n Xato: " + e.getMessage())
                            .replyMarkup(DoctorUtil.getEditProfileMenu())
                            .build();
                }
            }
        }

        if (isProcessingUpd(chatId)) {
            Doctor doctor = doctorUpdMap.get(chatId);
            DoctorState state = doctor.getState();
            String response = null;

            switch (state) {
                case FULL_NAME_UZ -> {
                    doctor.setFullName_uz(text);
                    response = "✅ O'zbekcha ismingiz yangilandi: " + text;
                }
                case FULL_NAME_RU -> {
                    doctor.setFullName_ru(text);
                    response = "✅ Ruscha ismingiz yangilandi: " + text;
                }
                case SPECIALIZATION_UZ -> {
                    doctor.setSpecialization_uz(text);
                    response = "✅ O'zbekcha mutaxassisligingiz yangilandi: " + text;
                }
                case SPECIALIZATION_RU -> {
                    doctor.setSpecialization_ru(text);
                    response = "✅ Ruscha mutaxassisligingiz yangilandi: " + text;
                }
                case EXPERIENCE_YEARS -> {
                    try {
                        int years = Integer.parseInt(text);
                        if (years < 1 || years > 100) {
                            return SendMessage.builder()
                                    .chatId(chatId)
                                    .text("❌ Iltimos, 1 dan 100 gacha bo'lgan son kiriting.")
                                    .replyMarkup(DoctorUtil.getEditProfileMenu())
                                    .build();
                        }
                        doctor.setExperienceYears(years);
                        response = "✅ Ish stajingiz yangilandi: " + years + " yil";
                    } catch (NumberFormatException e) {
                        return SendMessage.builder()
                                .chatId(chatId)
                                .text("❌ Iltimos, faqat son kiriting (masalan: 5)")
                                .replyMarkup(DoctorUtil.getEditProfileMenu())
                                .build();
                    }
                }
                case PHOTO -> {
                }
            }

            if (response != null) {
                doctorService.update(doctor);
                doctorUpdMap.remove(chatId);
                menuStateMap.put(chatId, MenuState.EDIT_PROFILE);
                return SendMessage.builder()
                        .chatId(chatId)
                        .text(response)
                        .replyMarkup(DoctorUtil.getEditProfileMenu())
                        .build();
            }
        }

        MenuState currentState = menuStateMap.getOrDefault(chatId, MenuState.MAIN);

        switch (currentState) {
            case MAIN -> {
                if ("/start".equals(text)) {
                    menuStateMap.put(chatId, MenuState.MAIN);
                    return SendMessage.builder()
                            .chatId(chatId)
                            .text("👨‍⚕️ Assalomu alaykum! Doktor paneliga xush kelibsiz.\nQuyidagi menyudan tanlang:")
                            .replyMarkup(DoctorUtil.getMainMenu())
                            .build();
                } else if ("Mening profilim".equals(text)) {
                    menuStateMap.put(chatId, MenuState.PROFILE);
                    return getProfileStats(chatId);
                } else if ("Mening statistikam".equals(text)) {
                    return getStatistics(chatId);
                } else {
                    return unknownCommand(chatId);
                }
            }
            case PROFILE -> {
                if ("Profil o'zgartirish".equals(text)) {
                    menuStateMap.put(chatId, MenuState.EDIT_PROFILE);
                    return SendMessage.builder()
                            .chatId(chatId)
                            .text("✏️ Qaysi ma'lumotni o'zgartirmoqchisiz?")
                            .replyMarkup(DoctorUtil.getEditProfileMenu())
                            .build();
                } else if ("Orqaga".equals(text)) {
                    menuStateMap.put(chatId, MenuState.MAIN);
                    return SendMessage.builder()
                            .chatId(chatId)
                            .text("🔙 Asosiy menyuga qaytdingiz")
                            .replyMarkup(DoctorUtil.getMainMenu())
                            .build();
                } else {
                    return unknownCommand(chatId);
                }
            }
            case EDIT_PROFILE -> {
                if (text == null) {
                    return unknownCommand(chatId);
                }
                if ("Orqaga".equals(text)) {
                    menuStateMap.put(chatId, MenuState.PROFILE);
                    return getProfileStats(chatId);
                } else if (text.startsWith("Ismni o'zgartirish") ||
                        text.startsWith("Mutaxassislikni o'zgartirish") ||
                        "Stajni o'zgartirish".equals(text) ||
                        "Rasmni o'zgartirish".equals(text)) {
                    return startUpdate(chatId, text);
                } else {
                    return unknownCommand(chatId);
                }
            }
            default -> {
                return unknownCommand(chatId);
            }
        }
    }

    private SendMessage startUpdate(Long chatId, String command) {
        Optional<Doctor> opt = doctorService.getDoctorByChatId(chatId);
        if (opt.isEmpty()) {
            return SendMessage.builder()
                    .chatId(chatId)
                    .text("❌ Profilingiz topilmadi")
                    .replyMarkup(DoctorUtil.getMainMenu())
                    .build();
        }

        Doctor doctor = opt.get();
        DoctorState state = null;
        String prompt = "";

        switch (command) {
            case "Ismni o'zgartirish (uzb)" -> {
                state = DoctorState.FULL_NAME_UZ;
                prompt = "✏️ Yangi ismingizni (o'zbekcha) kiriting:";
            }
            case "Ismni o'zgartirish (rus)" -> {
                state = DoctorState.FULL_NAME_RU;
                prompt = "✏️ Введите новое имя (на русском):";
            }
            case "Mutaxassislikni o'zgartirish (uzb)" -> {
                state = DoctorState.SPECIALIZATION_UZ;
                prompt = "✏️ Yangi mutaxassislikni (o'zbekcha) kiriting:";
            }
            case "Mutaxassislikni o'zgartirish (rus)" -> {
                state = DoctorState.SPECIALIZATION_RU;
                prompt = "✏️ Введите новую специальность (на русском):";
            }
            case "Stajni o'zgartirish" -> {
                state = DoctorState.EXPERIENCE_YEARS;
                prompt = "✏️ Ish stajingizni (yillarda) kiriting, faqat son:";
            }
            case "Rasmni o'zgartirish" -> {
                state = DoctorState.PHOTO;
                prompt = "📸 Iltimos, yangi rasmingizni yuboring (fayl yoki rasm)";
            }
            default -> {
                return unknownCommand(chatId);
            }
        }

        doctor.setState(state);
        doctorUpdMap.put(chatId, doctor);
        return SendMessage.builder()
                .chatId(chatId)
                .text(prompt)
                .replyMarkup(DoctorUtil.getEditProfileMenu())
                .build();
    }

    private SendMessage getProfileStats(Long chatId) {
        Optional<Doctor> optionalDoctor = doctorService.getDoctorByChatId(chatId);
        if (optionalDoctor.isEmpty()) {
            return SendMessage.builder()
                    .chatId(chatId)
                    .text("❌ Profilingiz topilmadi")
                    .replyMarkup(DoctorUtil.getMainMenu())
                    .build();
        }

        Doctor doctor = optionalDoctor.get();
        String profileStats = """
                👨‍⚕️ <b>%s</b>

                🩺 <b>Mutaxassisligi:</b> %s
                💼 <b>Tajriba:</b> %d yil
                📋 <b>Qabul qilingan bemorlar:</b> %d ta
                """.formatted(
                doctor.getFullName_uz(),
                doctor.getSpecialization_uz(),
                doctor.getExperienceYears(),
                appointmentLogService.countAcceptedAppointments(doctor.getId())
        );

        return SendMessage.builder()
                .chatId(chatId)
                .text(profileStats)
                .parseMode(ParseMode.HTML)
                .replyMarkup(DoctorUtil.getProfileMenu())
                .build();
    }

    private SendMessage getStatistics(Long chatId) {
        Optional<Doctor> opt = doctorService.getDoctorByChatId(chatId);
        if (opt.isEmpty()) {
            return SendMessage.builder()
                    .chatId(chatId)
                    .text("❌ Profilingiz topilmadi")
                    .replyMarkup(DoctorUtil.getMainMenu())
                    .build();
        }
        Doctor doctor = opt.get();
        String stats = """
                📊 <b>Sizning statistikangiz</b>

                ✅ Qabul qilingan bemorlar: %d
                """.formatted(
                appointmentLogService.countAcceptedAppointments(doctor.getId())
        );
        menuStateMap.put(chatId, MenuState.MAIN);
        return SendMessage.builder()
                .chatId(chatId)
                .text(stats)
                .parseMode(ParseMode.HTML)
                .replyMarkup(DoctorUtil.getMainMenu())
                .build();
    }

    private SendMessage unknownCommand(Long chatId) {
        menuStateMap.put(chatId, MenuState.MAIN);
        return SendMessage.builder()
                .chatId(chatId)
                .text("❓ Tushunarsiz buyruq. Iltimos, menyudan tanlang.")
                .replyMarkup(DoctorUtil.getMainMenu())
                .build();
    }

    public boolean isProcessingUpd(Long chatId) {
        return doctorUpdMap.containsKey(chatId);
    }
}