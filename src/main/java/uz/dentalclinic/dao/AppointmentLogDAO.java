package uz.dentalclinic.dao;

import jakarta.persistence.TypedQuery;
import uz.dentalclinic.entity.Appointment;
import uz.dentalclinic.entity.AppointmentLog;

import java.time.LocalDateTime;
import java.util.List;

public class AppointmentLogDAO extends PersistenceUtil {

    public void save(AppointmentLog appointmentLog) {
        beginTransaction();
        entityManager.persist(appointmentLog);
        commitTransaction();
    }


    public int countDoctorAppointments(long doctorId) {
        try {
            TypedQuery<Long> query = entityManager.createQuery(
                    "select count(a) from appointment_logs a where a.doctorId = :docId", Long.class);
            Long count = query.setParameter("docId", doctorId).getSingleResult();
            return count != null ? count.intValue() : 0;
        } catch (Exception e) {
            throw new RuntimeException("Failed to count appointments for doctor " + doctorId, e);
        }
    }

    public List<Appointment> getByPeriod(LocalDateTime from) {

        beginTransaction();

        TypedQuery<Appointment> query = entityManager.createQuery(
                "from appointments a where a.date >= :from",
                Appointment.class
        );

        query.setParameter("from", from);

        List<Appointment> resultList = query.getResultList();

        commitTransaction();

        return resultList;
    }



}
