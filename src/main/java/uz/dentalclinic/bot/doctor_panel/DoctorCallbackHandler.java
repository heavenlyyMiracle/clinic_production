package uz.dentalclinic.bot.doctor_panel;

import org.telegram.telegrambots.meta.api.methods.updatingmessages.EditMessageText;
import org.telegram.telegrambots.meta.api.objects.CallbackQuery;
import uz.dentalclinic.dao.AppointmentLogDAO;
import uz.dentalclinic.entity.Appointment;
import uz.dentalclinic.entity.AppointmentLog;
import uz.dentalclinic.entity.Doctor;
import uz.dentalclinic.enums.AppointmentStatus;
import uz.dentalclinic.service.AppointmentService;
import uz.dentalclinic.service.DoctorService;
import uz.dentalclinic.utils.DoctorUtil;

import java.time.LocalDateTime;
import java.util.Objects;
import java.util.Optional;

public class DoctorCallbackHandler {

    private final DoctorService service = DoctorService.getInstance();
    private final AppointmentService appointmentService = new AppointmentService();
    private final AppointmentLogDAO appointmentLogDAO = new AppointmentLogDAO();
    public EditMessageText handleCallback(CallbackQuery callbackQuery) {

        String data = callbackQuery.getData();
        long doctorId = callbackQuery.getFrom().getId();
        Long chatId = callbackQuery.getMessage().getChatId();


        if (data.startsWith("accept")) {
            int id = Integer.parseInt(data.substring(data.indexOf(":")+1));

            Appointment appointment = appointmentService.getAppointment(id);
            Optional<Doctor> doctorByChatId = service.getDoctorByTelegramId(doctorId);
            if (doctorByChatId.isPresent() && Objects.nonNull(appointment)) {
                Doctor doctor = doctorByChatId.get();
                String fullNameUz = doctor.getFullName_uz();

                AppointmentLog appointmentLog = AppointmentLog.builder()
                        .acceptedTime(LocalDateTime.now())
                        .doctorId(doctor.getId())
                        .appointmentId(appointment.getId())
                        .build();

                appointmentLogDAO.save(appointmentLog);

                appointment.setStatus(AppointmentStatus.QABUL_QILINGAN);
                appointmentService.update(appointment);
                Integer messageId = callbackQuery.getMessage().getMessageId();

                return DoctorUtil.createAcceptedMessage(appointment, chatId , messageId, fullNameUz );

            }



        }

        return null;
    }


}
