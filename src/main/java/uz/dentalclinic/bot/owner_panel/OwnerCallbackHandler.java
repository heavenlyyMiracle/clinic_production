package uz.dentalclinic.bot.owner_panel;

import org.telegram.telegrambots.meta.api.methods.send.SendMessage;
import org.telegram.telegrambots.meta.api.objects.CallbackQuery;


public class OwnerCallbackHandler {

    private final DoctorConfiguration doctorConfiguration = new DoctorConfiguration();
    private final ServiceConfiguration serviceConfiguration =  ServiceConfiguration.getInstance();
    private final MonitoringHandler  monitoringHandler = new MonitoringHandler();
    public SendMessage handleCallback(CallbackQuery callbackQuery) {

        String data = callbackQuery.getData();

        if (data.startsWith("monitoring")) {

            return monitoringHandler.getMonitoring(callbackQuery);

        }

        else if (data.startsWith("service_edit")) {

            return serviceConfiguration.handleServiceCallback(callbackQuery);

        }

        else if (data.startsWith("service_delete")) {

            return serviceConfiguration.handleServiceCallback(callbackQuery);

        }

        else if (data.startsWith("doctor_delete")) {
            return doctorConfiguration.handleDoctorCallback(callbackQuery);
        }
        else if (data.startsWith("doctor_get")) {
            return doctorConfiguration.handleDoctorCallback(callbackQuery);
        }



        return null;
    }



}
