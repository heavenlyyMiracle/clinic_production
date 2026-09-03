package uz.dentalclinic.utils;

import org.telegram.telegrambots.meta.api.objects.replykeyboard.InlineKeyboardMarkup;
import org.telegram.telegrambots.meta.api.objects.replykeyboard.ReplyKeyboardMarkup;
import org.telegram.telegrambots.meta.api.objects.replykeyboard.buttons.InlineKeyboardButton;
import org.telegram.telegrambots.meta.api.objects.replykeyboard.buttons.InlineKeyboardRow;
import org.telegram.telegrambots.meta.api.objects.replykeyboard.buttons.KeyboardButton;
import org.telegram.telegrambots.meta.api.objects.replykeyboard.buttons.KeyboardRow;
import uz.dentalclinic.entity.ClinicService;
import uz.dentalclinic.entity.Doctor;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Function;

public class OwnerUtil {

    private static final int GRID_COLUMNS = 3;


    public static ReplyKeyboardMarkup createOwnerKeyboard() {

        KeyboardRow row = new KeyboardRow();

        row.add(new KeyboardButton("Monitoring"));
        row.add(new KeyboardButton("Servis"));
        row.add(new KeyboardButton("Do'ktor"));

        return buildReplyKeyboard(row);
    }

    public static ReplyKeyboardMarkup createDoctorKeyboard() {

        KeyboardRow row1 = new KeyboardRow();

        row1.add(new KeyboardButton("Do'ktor qo'shish"));
        row1.add(new KeyboardButton("Do'ktor o'chirish"));

        KeyboardRow row2 = new KeyboardRow();

        row2.add(new KeyboardButton("Hamma do'ktorlar"));
        row2.add(new KeyboardButton("Orqaga"));

        return buildReplyKeyboard(row1, row2);
    }



    public static ReplyKeyboardMarkup createServiceKeyboard() {

        KeyboardRow row1 = new KeyboardRow();

        row1.add(new KeyboardButton("Servis yaratish"));
        row1.add(new KeyboardButton("Servisni o'zgartirish"));

        KeyboardRow row2 = new KeyboardRow();

        row2.add(new KeyboardButton("Servisni o'chirish"));
        row2.add(new KeyboardButton("Orqaga"));

        return buildReplyKeyboard(row1, row2);
    }


    public static ReplyKeyboardMarkup createLoginKeyboard() {

        KeyboardRow row = new KeyboardRow();

        row.add(new KeyboardButton("Kabinetga kirish"));

        return buildReplyKeyboard(row);
    }


    public static ReplyKeyboardMarkup createBackKeyboard() {

        KeyboardRow row = new KeyboardRow();

        row.add(new KeyboardButton("Orqaga"));

        return buildReplyKeyboard(row);
    }

    public static InlineKeyboardMarkup createMonitoringKeyboard() {

        List<InlineKeyboardRow> rows = new ArrayList<>();

        InlineKeyboardRow periodRow = new InlineKeyboardRow();

        periodRow.add(
                createInlineButton("1 kun", "monitoring:1")
        );

        periodRow.add(
                createInlineButton("31 kun", "monitoring:31")
        );

        periodRow.add(
                createInlineButton("365 kun", "monitoring:365")
        );

        rows.add(periodRow);

        InlineKeyboardRow allRow = new InlineKeyboardRow();

        allRow.add(
                createInlineButton("Hammasi", "monitoring:all")
        );

        rows.add(allRow);

        return new InlineKeyboardMarkup(rows);
    }

    private static InlineKeyboardButton createInlineButton(
            String text,
            String callbackData
    ) {

        return InlineKeyboardButton.builder()
                .text(text)
                .callbackData(callbackData)
                .build();
    }
    private static ReplyKeyboardMarkup buildReplyKeyboard(
            KeyboardRow... rows
    ) {

        return ReplyKeyboardMarkup.builder()
                .keyboard(new ArrayList<>(List.of(rows)))
                .resizeKeyboard(true)
                .oneTimeKeyboard(false)
                .build();
    }

    private static <T> InlineKeyboardMarkup buildGridKeyboard(
            List<T> items,
            Function<T, String> textExtractor,
            String callbackPrefix,
            Function<T, Object> idExtractor
    ) {

        List<InlineKeyboardRow> rows = new ArrayList<>();

        if (items == null || items.isEmpty()) {
            return new InlineKeyboardMarkup(rows);
        }

        InlineKeyboardRow row = new InlineKeyboardRow();

        for (T item : items) {

            InlineKeyboardButton button =
                    InlineKeyboardButton.builder()
                            .text(textExtractor.apply(item))
                            .callbackData(
                                    callbackPrefix + ":" +
                                            idExtractor.apply(item)
                            )
                            .build();

            row.add(button);

            if (row.size() == GRID_COLUMNS) {
                rows.add(row);
                row = new InlineKeyboardRow();
            }
        }

        if (!row.isEmpty()) {
            rows.add(row);
        }

        return new InlineKeyboardMarkup(rows);
    }


    public static InlineKeyboardMarkup createDoctorDeleteKeyboard(
            List<Doctor> doctors
    ) {

        return buildGridKeyboard(
                doctors,
                Doctor::getFullName_uz,
                "doctor_delete",
                Doctor::getId
        );
    }

    public static InlineKeyboardMarkup createDoctorsKeyboard(
            List<Doctor> doctors
    ) {

        return buildGridKeyboard(
                doctors,
                Doctor::getFullName_uz,
                "doctor_get",
                Doctor::getId
        );
    }

    public static InlineKeyboardMarkup createServiceEditKeyboard(
            List<ClinicService> services
    ) {

        return buildGridKeyboard(
                services,
                ClinicService::getName_uz,
                "service_edit",
                ClinicService::getId
        );
    }

    public static InlineKeyboardMarkup createServiceDeleteKeyboard(
            List<ClinicService> services
    ) {

        return buildGridKeyboard(
                services,
                ClinicService::getName_uz,
                "service_delete",
                ClinicService::getId
        );
    }
}
