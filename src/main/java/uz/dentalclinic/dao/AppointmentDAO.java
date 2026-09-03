package uz.dentalclinic.dao;
import uz.dentalclinic.entity.Appointment;
import uz.dentalclinic.entity.AppointmentLog;


public class AppointmentDAO extends PersistenceUtil {


    public void save(Appointment appointment) {

        beginTransaction();
        entityManager.persist(appointment);
        commitTransaction();

    }

    public Appointment findById(int id) {
        return entityManager.find(Appointment.class, id);
    }



}
