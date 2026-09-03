package uz.dentalclinic.service;

import uz.dentalclinic.dao.AppointmentDAO;
import uz.dentalclinic.dao.AppointmentLogDAO;
import uz.dentalclinic.entity.AppointmentLog;

public class AppointmentLogService {


    private final AppointmentLogDAO appointmentLogDAO = new AppointmentLogDAO();


    public void save(AppointmentLog appointmentLog) {
        appointmentLogDAO.save(appointmentLog);
    }

    public int countAcceptedAppointments(long id) {
        return appointmentLogDAO.countDoctorAppointments(id);
    }
}
