package uz.dentalclinic.utils;

import org.telegram.telegrambots.client.okhttp.OkHttpTelegramClient;
import org.telegram.telegrambots.meta.generics.TelegramClient;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public class AppConfig {

    private static final Properties PROPERTIES = new Properties();

    static {
        try (InputStream inputStream = AppConfig.class
                .getClassLoader()
                .getResourceAsStream("application.properties")) {

            if (inputStream == null) {
                throw new RuntimeException("application.properties not found");
            }

            PROPERTIES.load(inputStream);

        } catch (IOException e) {
            throw new RuntimeException("Failed to load application.properties", e);
        }
    }

    public static long getTelegramGroupId() {
        return Long.parseLong(PROPERTIES.getProperty("telegram.group.id"));
    }

    public static String getTelegramBotToken() {
        return PROPERTIES.getProperty("telegram.bot.token");
    }

    public static long getTelegramOwnerId() {
        return Long.parseLong(PROPERTIES.getProperty("telegram.bot.owner"));
    }

    public static TelegramClient getTelegramClient() {
        return new OkHttpTelegramClient(AppConfig.getTelegramBotToken());
    }


    public static String getDoctorsUploadPath() {
        return "/home/miracle/IdeaProjects/Projects/DentalClinic/src/main/webapp/uploads/doctors";
    }
}