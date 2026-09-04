package uz.dentalclinic.utils;

import org.telegram.telegrambots.meta.api.methods.send.SendMessage;
import org.telegram.telegrambots.meta.api.methods.updatingmessages.EditMessageText;
import org.telegram.telegrambots.meta.api.objects.replykeyboard.InlineKeyboardMarkup;
import org.telegram.telegrambots.meta.api.objects.replykeyboard.ReplyKeyboardMarkup;
import org.telegram.telegrambots.meta.api.objects.replykeyboard.buttons.InlineKeyboardButton;
import org.telegram.telegrambots.meta.api.objects.replykeyboard.buttons.InlineKeyboardRow;
import org.telegram.telegrambots.meta.api.objects.replykeyboard.buttons.KeyboardRow;
import uz.dentalclinic.entity.Appointment;
import uz.dentalclinic.enums.AppointmentStatus;

import java.time.format.DateTimeFormatter;
import java.util.List;

public class DoctorUtil {


    private static String buildAppointmentText(
            Appointment appointment
    ) {

        return "🦷 Yangi ariza\n\n" +
                "👤 Ism: " + appointment.getFullName() + "\n" +
                "📞 Telefon: " + appointment.getPhoneNumber() + "\n" +
                "🦷 Xizmat: " + appointment.getService() + "\n" +
                "💬 Izoh: " + appointment.getComment() + "\n" +
                "📅 Sana: " + appointment.getDate().format(DateTimeFormatter.ofPattern("dd.MM.yyyy")) + "\n" +
                "📌 Holat: " + getAppointmentStatus(appointment.getStatus());
    }

    private static String getAppointmentStatus(AppointmentStatus status) {
        return status.equals(AppointmentStatus.KUTILMOQDA) ? "Kutilmoqda" : "Qabul qilingan";
    }

    public static SendMessage createAppointmentMessage(
            Appointment appointment,
            Long chatId
    ) {

        InlineKeyboardButton acceptButton =
                InlineKeyboardButton.builder()
                        .text("✅ Qabul qilish")
                        .callbackData(
                                "accept:" + appointment.getId()
                        )
                        .build();

        InlineKeyboardRow row = new InlineKeyboardRow();
        row.add(acceptButton);

        InlineKeyboardMarkup keyboard =
                InlineKeyboardMarkup.builder()
                        .keyboardRow(row)
                        .build();

        return SendMessage.builder()
                .chatId(chatId)
                .text(buildAppointmentText(appointment))
                .replyMarkup(keyboard)
                .build();
    }


    public static EditMessageText createAcceptedMessage(
            Appointment appointment,
            Long chatId,
            Integer messageId,
            String doctorName
    ) {

        return EditMessageText.builder()
                .chatId(chatId)
                .messageId(messageId)
                .text(
                        buildAppointmentText(appointment) +
                                "\n\n👨‍⚕️ Qabul qildi: " +
                                doctorName
                )
                .build();
    }

    public static ReplyKeyboardMarkup getMainMenu() {
        KeyboardRow row1 = new KeyboardRow();
        row1.add("Mening profilim");
        row1.add("Mening statistikam");

        return ReplyKeyboardMarkup.builder()
                .keyboard(List.of(row1))
                .resizeKeyboard(true)
                .oneTimeKeyboard(false)
                .build();
    }

    public static ReplyKeyboardMarkup getProfileMenu() {
        KeyboardRow row1 = new KeyboardRow();
        row1.add("Profil o'zgartirish");
        row1.add("Orqaga");

        return ReplyKeyboardMarkup.builder()
                .keyboard(List.of(row1))
                .resizeKeyboard(true)
                .oneTimeKeyboard(false)
                .build();
    }


    public static ReplyKeyboardMarkup getEditProfileMenu() {
        KeyboardRow row1 = new KeyboardRow();
        row1.add("Ismni o'zgartirish (uzb)");
        row1.add("Ismni o'zgartirish (rus)");

        KeyboardRow row2 = new KeyboardRow();
        row2.add("Mutaxassislikni o'zgartirish (uzb)");
        row2.add("Mutaxassislikni o'zgartirish (rus)");

        KeyboardRow row3 = new KeyboardRow();
        row3.add("Stajni o'zgartirish");
        row3.add("Rasmni o'zgartirish");

        KeyboardRow row4 = new KeyboardRow();
        row4.add("Orqaga");

        return ReplyKeyboardMarkup.builder()
                .keyboard(List.of(row1, row2, row3, row4))
                .resizeKeyboard(true)
                .oneTimeKeyboard(false)
                .build();
    }
}
