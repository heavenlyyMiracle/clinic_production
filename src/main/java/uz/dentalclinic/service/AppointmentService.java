package uz.dentalclinic.service;

import org.telegram.telegrambots.client.okhttp.OkHttpTelegramClient;
import uz.dentalclinic.dao.AppointmentDAO;
import uz.dentalclinic.dao.AppointmentLogDAO;
import uz.dentalclinic.dto.AppointmentDTO;
import uz.dentalclinic.entity.Appointment;
import uz.dentalclinic.enums.AppointmentStatus;
import uz.dentalclinic.utils.AppConfig;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class AppointmentService {
    private final AppointmentDAO appointmentDAO = new AppointmentDAO();
    private final ExecutorService executor = Executors.newSingleThreadExecutor();
    private final DoctorService doctorService = DoctorService.getInstance();
    private final AppointmentLogDAO appointmentLogDAO = new AppointmentLogDAO();
    public void createAppointment(AppointmentDTO appointmentDTO) {

        String fullName = appointmentDTO.fullName();
        String phoneNumber = appointmentDTO.phoneNumber();
        String comment = appointmentDTO.comment();
        String service = appointmentDTO.service();
        AppointmentStatus status = AppointmentStatus.KUTILMOQDA;
        LocalDateTime createdAt = LocalDateTime.now();


        Appointment appointment = Appointment.builder()

                .fullName(fullName)
                .phoneNumber(phoneNumber)
                .comment(comment)
                .service(service)
                .status(status)
                .date(createdAt)
                .build();
        executor.submit(() -> {
            appointmentDAO.save(appointment);
            doctorService.notifyDoctors(appointment);

        });
    }

    public Appointment getAppointment(int id) {
        return appointmentDAO.findById(id);
    }


    public String getStatistics(String period) {

        LocalDateTime from = switch (period) {
            case "1" -> LocalDateTime.now().minusDays(1);
            case "7" -> LocalDateTime.now().minusDays(7);
            case "31" -> LocalDateTime.now().minusDays(31);
            case "365" -> LocalDateTime.now().minusDays(365);
            case "all" -> LocalDateTime.now().minusYears(2000);
            default -> throw new IllegalArgumentException("Unknown period");
        };

        List<Appointment> appointmentList = appointmentLogDAO.getByPeriod(from);

        int accepted = appointmentList
                .stream()
                .filter(appointment -> appointment.getStatus() == AppointmentStatus.QABUL_QILINGAN)
                .toList().size();

        int pending = appointmentList.size()-accepted;

        int total = appointmentList.size();

        return """
            📊 Monitoring

            Davr: %s

            Arizalar: %d
            Qabul qilingan: %d
            Kutilmoqda: %d

            """.formatted(
                getPeriodName(period),
                total,
                accepted,
                pending
        );
    }


    public String getPeriodName(String period) {
        return switch (period) {
            case "1" -> "Oxirgi 1 kun";
            case "7" -> "Oxirgi 7 kun";
            case "31" -> "Oxirgi 31 kun";
            case "365" -> "Oxirgi 365 kun";
            case "all" -> "Barcha vaqt";
            default -> throw new IllegalArgumentException("Unknown period: " + period);
        };
    }


    public void update(Appointment appointment) {
        appointmentDAO.save(appointment);
    }
}
