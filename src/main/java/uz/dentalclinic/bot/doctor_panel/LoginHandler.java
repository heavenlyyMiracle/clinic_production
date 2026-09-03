package uz.dentalclinic.bot.doctor_panel;

import org.telegram.telegrambots.client.okhttp.OkHttpTelegramClient;
import org.telegram.telegrambots.meta.api.methods.send.SendMessage;
import org.telegram.telegrambots.meta.api.objects.message.Message;
import org.telegram.telegrambots.meta.api.objects.photo.PhotoSize;
import uz.dentalclinic.dao.DoctorRegistrationCodeDAO;
import uz.dentalclinic.entity.Doctor;
import uz.dentalclinic.entity.DoctorRegistrationCode;
import uz.dentalclinic.enums.DoctorState;
import uz.dentalclinic.service.DoctorService;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

public class LoginHandler {
    private final DoctorPhotoService doctorPhotoService;

    public LoginHandler(OkHttpTelegramClient telegramClient) {
        this.doctorPhotoService = new DoctorPhotoService(telegramClient);
    }

    private final DoctorRegistrationCodeDAO doctorRegistrationCodeDAO = new DoctorRegistrationCodeDAO();
    private final Map<Long, Doctor> doctorMap = new HashMap<>();
    private final DoctorService doctorService = DoctorService.getInstance();

    public SendMessage handle(Message message) {
        Long chatId = message.getChatId();
        String text = message.hasText() ? message.getText() : null;

        if (isProcessingLogin(chatId)) {
            Doctor doctor = doctorMap.get(chatId);
            DoctorState state = doctor.getState();

            if (state != DoctorState.PHOTO && (text == null || text.isEmpty())) {
                return SendMessage.builder()
                        .chatId(chatId)
                        .text("Iltimos, matn kiriting.")
                        .build();
            }

            String responseText = switch (state) {
                case FULL_NAME_UZ -> {
                    doctor.setFullName_uz(text);
                    doctor.setState(DoctorState.FULL_NAME_RU);
                    doctorMap.put(chatId, doctor);
                    yield "Ismingizni ruschada kiriting";
                }
                case FULL_NAME_RU -> {
                    doctor.setFullName_ru(text);
                    doctor.setState(DoctorState.SPECIALIZATION_UZ);
                    doctorMap.put(chatId, doctor);
                    yield "Mutaxassislikni o'zbekchasini kiriting:";
                }
                case SPECIALIZATION_UZ -> {
                    doctor.setSpecialization_uz(text);
                    doctor.setState(DoctorState.SPECIALIZATION_RU);
                    doctorMap.put(chatId, doctor);
                    yield "Mutaxassislikni ruschasini kiriting:";
                }
                case SPECIALIZATION_RU -> {
                    doctor.setSpecialization_ru(text);
                    doctor.setState(DoctorState.EXPERIENCE_YEARS);
                    doctorMap.put(chatId, doctor);
                    yield "Ish stajni kiriting (son bilan):";
                }
                case EXPERIENCE_YEARS -> {
                    try {
                        int experienceYears = Integer.parseInt(text);
                        if (experienceYears <= 0 || experienceYears > 100) {
                            throw new NumberFormatException("To'g'ri sonni kiriting (1-100)");
                        }
                        doctor.setExperienceYears(experienceYears);
                        doctor.setState(DoctorState.PHOTO);
                        doctorMap.put(chatId, doctor);
                        yield """
                                Fotografiyani yuklang
                                default so'zini yozing agar fotografiyani yuklashni xohlamasangiz
                                """;
                    } catch (NumberFormatException e) {
                        yield e.getMessage();
                    }
                }
                case PHOTO -> {
                    String fileId = null;

                    if (message.hasPhoto()) {
                        List<PhotoSize> photos = message.getPhoto();
                        PhotoSize photo = photos.get(photos.size() - 1);
                        fileId = photo.getFileId();
                    } else if (message.hasDocument()) {
                        var document = message.getDocument();
                        String mimeType = document.getMimeType();
                        if (mimeType != null && mimeType.startsWith("image/")) {
                            fileId = document.getFileId();
                        } else {
                            yield "Iltimos, rasm yuboring (JPG, PNG, GIF va b.) yoki 'default' deb yozing.";
                        }
                    }

                    if (fileId != null) {
                        try {
                            String photoUrl = doctorPhotoService.savePhoto(fileId, chatId);
                            doctor.setPhotoUrl(photoUrl);
                            doctorMap.remove(chatId);
                            doctorService.save(doctor);
                            yield """
                                    Profil muvaffaqiyatli yaratildi ✅
                                    
                                    Tizimga kirish uchun /start ni yuboring.
                                    """;
                        } catch (Exception e) {
                            e.printStackTrace();
                            yield """
                                    Rasmni saqlashda xatolik yuz berdi.
                                    Boshqa rasm yuborib ko'ring.
                                    """;
                        }
                    }

                    if (text != null && text.equalsIgnoreCase("default")) {
                        doctor.setPhotoUrl("default");
                        doctorMap.remove(chatId);
                        Long id = message.getFrom().getId();
                        doctorService.save(doctor);
                        yield """
                                Profil muvaffaqiyatli yaratildi ✅
                                
                                Tizimga kirish uchun /start ni yuboring.
                                """;
                    }

                    yield "Iltimos, rasm yuboring (rasm yoki hujjat sifatida) yoki 'default' deb yozing.";
                }
            };

            return SendMessage.builder()
                    .chatId(chatId)
                    .text(responseText)
                    .build();
        }

        if (text == null) {
            return SendMessage.builder()
                    .chatId(chatId)
                    .text("Iltimos, registratsiya kodini yuboring.")
                    .build();
        }

        if (text.equals("/start")) {
            return SendMessage.builder()
                    .chatId(chatId)
                    .text("Kabinetga kirish uchun kodni kiriting")
                    .build();
        }

        Optional<DoctorRegistrationCode> byCode = doctorRegistrationCodeDAO.findByCode(text);
        if (byCode.isEmpty()) {
            return SendMessage.builder()
                    .chatId(chatId)
                    .text("Kod xato, qaytadan urunib ko'ring")
                    .build();
        }

        DoctorRegistrationCode code = byCode.get();
        Long id = message.getFrom().getId();
        Doctor doctor = Doctor.builder()
                .chatId(chatId)
                .telegramId(id)
                .state(DoctorState.FULL_NAME_UZ)
                .build();

        doctorRegistrationCodeDAO.delete(code);
        doctorMap.put(chatId, doctor);

        return SendMessage.builder()
                .chatId(chatId)
                .text("Ismingizni o'zbekchada kiriting")
                .build();
    }

    public boolean isProcessingLogin(long chatId) {
        return doctorMap.containsKey(chatId);
    }
}