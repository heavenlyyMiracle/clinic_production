package uz.dentalclinic.dao;

import uz.dentalclinic.entity.Doctor;
import uz.dentalclinic.entity.DoctorRegistrationCode;

import java.util.Optional;

public class DoctorRegistrationCodeDAO extends PersistenceUtil {


    public void save(DoctorRegistrationCode doctorRegistrationCode) {
        beginTransaction();
        entityManager.persist(doctorRegistrationCode);
        commitTransaction();
    }

    public void delete(DoctorRegistrationCode doctorRegistrationCode) {
        beginTransaction();
        entityManager.remove(doctorRegistrationCode);
        commitTransaction();
    }

    public Optional<DoctorRegistrationCode> findByCode(String code) {
        beginTransaction();
        DoctorRegistrationCode byId = entityManager.find(DoctorRegistrationCode.class, code);
        commitTransaction();
        return Optional.ofNullable(byId);
    }




}
