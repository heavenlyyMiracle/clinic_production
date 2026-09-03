package uz.dentalclinic.exceptions;

import org.telegram.telegrambots.meta.exceptions.TelegramApiException;

public class DoctorNotificationException extends RuntimeException {
    public DoctorNotificationException(String message, TelegramApiException e) {
        super(message);
    }
}
