package uz.dentalclinic.service;

import org.telegram.telegrambots.client.okhttp.OkHttpTelegramClient;
import uz.dentalclinic.dao.AppointmentDAO;
import uz.dentalclinic.dao.AppointmentLogDAO;
import uz.dentalclinic.dto.DoctorInfoDTO;
import uz.dentalclinic.entity.AppointmentLog;
import uz.dentalclinic.exceptions.DoctorNotificationException;
import uz.dentalclinic.dao.DoctorDAO;
import uz.dentalclinic.entity.Doctor;
import uz.dentalclinic.entity.Appointment;
import org.telegram.telegrambots.meta.api.methods.send.SendMessage;
import org.telegram.telegrambots.meta.exceptions.TelegramApiException;
import org.telegram.telegrambots.meta.generics.TelegramClient;
import uz.dentalclinic.utils.AppConfig;
import uz.dentalclinic.utils.DoctorUtil;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;
import java.util.Optional;

import static uz.dentalclinic.utils.AppConfig.getTelegramGroupId;

public class DoctorService {

    private static volatile DoctorService instance;
    private final TelegramClient telegramClient;
    private final DoctorDAO doctorDAO;
    private final AppointmentLogDAO appointmentLogDAO = new AppointmentLogDAO();
    private DoctorService(TelegramClient telegramClient, DoctorDAO doctorDAO) {
        this.telegramClient = telegramClient;
        this.doctorDAO = doctorDAO;
    }

    public static DoctorService getInstance() {
        DoctorService result = instance;
        if (result == null) {
            synchronized (DoctorService.class) {
                result = instance;
                if (result == null) {
                    instance = result = new DoctorService(
                            new OkHttpTelegramClient(AppConfig.getTelegramBotToken()),
                            new DoctorDAO()
                    );
                }
            }
        }
        return result;
    }

    public void notifyDoctors(Appointment appointment) {
        SendMessage message = DoctorUtil.createAppointmentMessage(
                appointment,
                getTelegramGroupId()
        );
        try {
            telegramClient.execute(message);
        } catch (TelegramApiException e) {
            throw new DoctorNotificationException(
                    "Failed to send notification for appointment id=" + appointment.getId(), e);
        }
    }

    public boolean delete(long id) {
        Optional<Doctor> byId = doctorDAO.findById(id);
        if (byId.isPresent()) {
            doctorDAO.delete(byId.get());
            return true;
        }
        return false;
    }

    public List<Doctor> getAllDoctors() {
        return doctorDAO.findAll();
    }

    public boolean isClinicPersonnel(long id) {
        Optional<Doctor> byChatId = doctorDAO.findByChatId(id);
        return byChatId.isPresent();
    }


    public Optional<Doctor> getDoctor(long id) {
        return doctorDAO.findById(id);
    }

    public Optional<Doctor> getDoctorByChatId(long id) {
        return doctorDAO.findByChatId(id);
    }

    public void save(Doctor doctor) {
        doctorDAO.save(doctor);
    }

    public void update(Doctor doctor) {
        doctorDAO.update(doctor);
    }

    public Optional<Doctor> getDoctorByTelegramId(long id) {
        return doctorDAO.findByTelegramId(id);
    }



}