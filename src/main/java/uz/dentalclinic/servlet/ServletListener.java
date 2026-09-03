package uz.dentalclinic.servlet;

import jakarta.servlet.ServletContextEvent;
import jakarta.servlet.ServletContextListener;
import jakarta.servlet.annotation.WebListener;

import uz.dentalclinic.bot.ClinicBot;

import uz.dentalclinic.utils.AppConfig;
import org.telegram.telegrambots.longpolling.TelegramBotsLongPollingApplication;

@WebListener
public class ServletListener implements ServletContextListener {

    private TelegramBotsLongPollingApplication botsApplication;


    @Override
    public void contextInitialized(ServletContextEvent sce) {
        String botToken = AppConfig.getTelegramBotToken();

        ClinicBot clinicBot = new ClinicBot();

        try {
            botsApplication = new TelegramBotsLongPollingApplication();
            botsApplication.registerBot(botToken, clinicBot);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }


    @Override
    public void contextDestroyed(ServletContextEvent sce) {

        if (botsApplication != null) {
            try {
                botsApplication.close();
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        }
    }
}