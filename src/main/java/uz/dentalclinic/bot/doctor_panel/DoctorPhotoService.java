package uz.dentalclinic.bot.doctor_panel;

import org.telegram.telegrambots.client.okhttp.OkHttpTelegramClient;
import org.telegram.telegrambots.meta.api.methods.GetFile;
import org.telegram.telegrambots.meta.api.objects.File;
import uz.dentalclinic.utils.AppConfig;

import java.io.IOException;
import java.io.InputStream;
import java.net.URL;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;

public class DoctorPhotoService {

    private final OkHttpTelegramClient telegramClient;

    private final Path uploadDirectory = Path.of(AppConfig.getDoctorsUploadPath());

    public DoctorPhotoService(OkHttpTelegramClient telegramClient) {
        this.telegramClient = telegramClient;
    }

    public String savePhoto(String fileId, long chatId) throws Exception {

        Files.createDirectories(uploadDirectory);

        GetFile getFile = new GetFile(fileId);

        File telegramFile = telegramClient.execute(getFile);

        String filePath = telegramFile.getFilePath();

        String extension = getExtension(filePath);

        String fileName = chatId + extension;

        Path destination = uploadDirectory.resolve(fileName);

        String downloadUrl =
                "https://api.telegram.org/file/bot"
                        + AppConfig.getTelegramBotToken()
                        + "/"
                        + filePath;

        try (InputStream inputStream = new URL(downloadUrl).openStream()) {

            Files.copy(
                    inputStream,
                    destination,
                    StandardCopyOption.REPLACE_EXISTING
            );
        }

        return "/uploads/doctors/" + fileName;
    }

    private String getExtension(String filePath) {

        int index = filePath.lastIndexOf(".");

        if (index == -1) {
            return ".jpg";
        }

        return filePath.substring(index);
    }
}