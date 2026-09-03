package uz.dentalclinic.bot.owner_panel;

import org.telegram.telegrambots.meta.api.methods.send.SendMessage;
import org.telegram.telegrambots.meta.api.methods.updatingmessages.DeleteMessage;
import org.telegram.telegrambots.meta.api.objects.CallbackQuery;
import org.telegram.telegrambots.meta.api.objects.message.Message;
import org.telegram.telegrambots.meta.api.objects.replykeyboard.InlineKeyboardMarkup;
import uz.dentalclinic.entity.ClinicService;
import uz.dentalclinic.enums.ServiceState;
import uz.dentalclinic.service.ClinicServiceManager;
import uz.dentalclinic.utils.OwnerUtil;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

public class ServiceConfiguration {

    private ServiceConfiguration() {}

    private static ServiceConfiguration instance;

    public static ServiceConfiguration getInstance() {
        if (instance == null) {
            instance = new ServiceConfiguration();
        }
        return instance;
    }

    private final ClinicServiceManager clinicServiceManager = new ClinicServiceManager();

    private final ClinicServiceManager serviceManager =
            new ClinicServiceManager();

    private final Map<Long, ClinicService> serviceCreateMap =
            new HashMap<>();
    private final Map<Long, ClinicService> serviceUpdateMap =
            new HashMap<>();

    private final Map<Long, ClinicService> serviceDeleteMap =
            new HashMap<>();






    public SendMessage menu(Message message) {

        return SendMessage.builder()
                .chatId(message.getChatId())
                .text("Servisni boshqarish uchun tugmani bosing")
                .replyMarkup(OwnerUtil.createServiceKeyboard())
                .build();
    }


    public SendMessage create(Message message) {

        Long chatId = message.getChatId();

        ClinicService service = ClinicService.builder()
                .serviceState(ServiceState.NAME_UZ)
                .build();

        serviceCreateMap.put(chatId, service);

        return SendMessage.builder()
                .chatId(chatId)
                .text("Servisni o'zbekcha nomini kiriting")
                .build();
    }

    public SendMessage updateFromList(Message message) {

        List<ClinicService> allServices = clinicServiceManager.getAll();
        Long chatId = message.getChatId();

        if (allServices.isEmpty()) {
            return SendMessage.builder()
                    .chatId(chatId)
                    .text("Servsilar topilmadi")
                    .build();
        }

        return SendMessage.builder()
                .chatId(chatId)
                .text("Qaysi servisni o'zgartirishni tanlang")
                .replyMarkup(OwnerUtil.createServiceEditKeyboard(clinicServiceManager.getAll()))
                .build();

    }


    public SendMessage handleCreate(Message message) {

        Long chatId = message.getChatId();
        String text = message.getText();

        ClinicService service = serviceCreateMap.get(chatId);

        String response;

        switch (service.getServiceState()) {

            case NAME_UZ -> {
                service.setName_uz(text);
                service.setServiceState(ServiceState.NAME_RU);

                response = "Servis uchun ruscha nomini kiriting";
            }

            case NAME_RU -> {
                service.setName_ru(text);
                service.setServiceState(ServiceState.DESCRIPTION_UZ);

                response = "Servis haqida o'zbekcha ma'lumot kiriting";
            }

            case DESCRIPTION_UZ -> {
                service.setDescription_uz(text);
                service.setServiceState(ServiceState.DESCRIPTION_RU);

                response = "Servis haqida ruscha ma'lumot kiriting";
            }

            case DESCRIPTION_RU -> {
                service.setDescription_ru(text);
                service.setServiceState(ServiceState.PRICE_FROM);

                response = "Servisni narxini kiriting";
            }

            case PRICE_FROM -> {

                try {

                    int priceFrom = Integer.parseInt(text);

                    service.setPriceFrom(priceFrom);

                    service.setServiceState(ServiceState.DONE);

                    serviceManager.save(service);

                    serviceCreateMap.remove(chatId);

                    response = "Servis yaratildi";

                } catch (NumberFormatException e) {

                    response = "Servisni narxini to'g'ri kiriting";
                }
            }

            default -> {

                serviceCreateMap.remove(chatId);

                response = "Xatolik yuz berdi. Qaytadan urinib ko'ring";
            }
        }

        return SendMessage.builder()
                .chatId(chatId)
                .text(response)
                .build();
    }

    public SendMessage handleUpdate(Message message) {

        Long chatId = message.getChatId();
        String text = message.getText();

        ClinicService service = serviceUpdateMap.get(chatId);


        String response;

        switch (service.getServiceState()) {

            case NAME_UZ -> {
                service.setName_uz(text);
                service.setServiceState(ServiceState.NAME_RU);

                response = "Servis uchun ruscha nomini kiriting";
            }

            case NAME_RU -> {
                service.setName_ru(text);
                service.setServiceState(ServiceState.DESCRIPTION_UZ);

                response = "Servis haqida o'zbekcha ma'lumot kiriting";
            }

            case DESCRIPTION_UZ -> {
                service.setDescription_uz(text);
                service.setServiceState(ServiceState.DESCRIPTION_RU);

                response = "Servis haqida ruscha ma'lumot kiriting";
            }

            case DESCRIPTION_RU -> {
                service.setDescription_ru(text);
                service.setServiceState(ServiceState.PRICE_FROM);

                response = "Servisni narxini kiriting";
            }

            case PRICE_FROM -> {

                try {

                    int priceFrom = Integer.parseInt(text);

                    service.setPriceFrom(priceFrom);

                    serviceManager.update(service);

                    serviceUpdateMap.remove(chatId);

                    response = "Servis o'zgartirildi";

                } catch (NumberFormatException e) {

                    response = "Servisni narxini to'g'ri kiriting";
                }
            }

            default -> {

                serviceUpdateMap.remove(chatId);

                response = "Xatolik yuz berdi. Qaytadan urinib ko'ring";
            }
        }

        return SendMessage.builder()
                .chatId(chatId)
                .text(response)
                .build();
    }

    public SendMessage handleServiceCallback(CallbackQuery callbackQuery) {

        String data = callbackQuery.getData();
        if (data.startsWith("service_delete")) {

            return handleServiceDelete(callbackQuery);
        }

        return handleServiceUpdate(callbackQuery);
    }

    public SendMessage handleServiceUpdate(CallbackQuery callbackQuery) {

        String data = callbackQuery.getData();
        Long chatId = callbackQuery.getMessage().getChatId();

        int id = Integer.parseInt(data.substring(data.indexOf(":")+1));

        ClinicService service = ClinicService
                .builder()
                .id(id)
                .serviceState(ServiceState.NAME_UZ)
                .build();
        serviceUpdateMap.put(chatId, service);

        return SendMessage.builder()
                .text("Servisni yangi o'zbekcha nomini kiriting")
                .chatId(chatId)
                .build();
    }

    public SendMessage handleServiceDelete(CallbackQuery callbackQuery) {
        String data = callbackQuery.getData();
        Long chatId = callbackQuery.getMessage().getChatId();
        int id = Integer.parseInt(data.substring(data.indexOf(":")+1));
        ClinicService byId = serviceManager.getById(id);

        if (Objects.isNull(byId)) {
            return SendMessage.builder()
                    .chatId(chatId)
                    .text("Servis topilmadi")
                    .build();
        }

        serviceManager.delete(byId);
        return SendMessage.builder()
                .chatId(chatId)
                .text("Servis o'chirildi")
                .build();
    }



    public boolean isProcessingCreate(Long chatId) {
        return serviceCreateMap.containsKey(chatId);
    }

    public boolean isProcessingUpdate(Long chatId) {
        return serviceUpdateMap.containsKey(chatId);
    }


    public SendMessage deleteService(Message message) {

        List<ClinicService> allServices = clinicServiceManager.getAll();

        Long chatId = message.getChatId();

        if (allServices.isEmpty()) {
            return SendMessage.builder()
                    .chatId(chatId)
                    .text("Servislar topilmadi")
                    .build();
        }

        return SendMessage.builder()
                .chatId(chatId)
                .text("Qaysi servisni o'chirishni xohlaysiz")
                .replyMarkup(OwnerUtil.createServiceDeleteKeyboard(allServices))
                .build();

    }

}