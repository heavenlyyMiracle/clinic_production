package uz.dentalclinic.dao;

import jakarta.persistence.TypedQuery;
import uz.dentalclinic.entity.Doctor;

import java.util.List;
import java.util.Optional;

public class DoctorDAO extends PersistenceUtil {

    public void save(Doctor doctor) {
        beginTransaction();
        entityManager.persist(doctor);
        commitTransaction();
    }

    public Optional<Doctor> findById(long id) {

        beginTransaction();
        Doctor doctor = entityManager.find(Doctor.class, id);
        commitTransaction();

        return Optional.ofNullable(doctor);

    }

    public Optional<Doctor> findByChatId(long id ) {
        beginTransaction();
        TypedQuery<Doctor> query = entityManager.createQuery("from doctors d where d.chatId = :chatId", Doctor.class);
        query.setParameter("chatId", id);
        Doctor singleResult = query.getSingleResultOrNull();
        commitTransaction();
        return Optional.ofNullable(singleResult);
    }

    public List<Doctor> findAll() {
        beginTransaction();
        List<Doctor> doctors = entityManager.createQuery("from doctors", Doctor.class).getResultList();
        commitTransaction();
        return doctors;
    }

    public void delete(Doctor doctor) {
        beginTransaction();
        entityManager.remove(doctor);
        commitTransaction();
    }

    public void update(Doctor doctor) {
        beginTransaction();
        entityManager.merge(doctor);
        commitTransaction();
    }


    public Optional<Doctor> findByTelegramId(long id) {

        beginTransaction();
        TypedQuery<Doctor> query = entityManager.createQuery("from doctors d where d.telegramId = :telegramId", Doctor.class);
        query.setParameter("telegramId", id);
        Doctor singleResult = query.getSingleResultOrNull();
        commitTransaction();
        return Optional.ofNullable(singleResult);


    }
}
