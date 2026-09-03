package uz.dentalclinic.dao;


import jakarta.persistence.TypedQuery;
import uz.dentalclinic.entity.ClinicService;

import java.util.List;

public class ClinicServiceDAO extends PersistenceUtil {


    public void save(ClinicService service) {

        beginTransaction();
        entityManager.persist(service);
        commitTransaction();

    }

    public List<ClinicService> findAll() {
        beginTransaction();
        List<ClinicService> serviceList = entityManager.createQuery("select s from ClinicService s", ClinicService.class).getResultList();
        commitTransaction();
        return serviceList;
    }

    public void update(ClinicService service) {
        beginTransaction();
        entityManager.merge(service);
        commitTransaction();
    }

    public void delete(ClinicService service) {
        beginTransaction();
        entityManager.remove(service);
        commitTransaction();
    }

    public ClinicService findById(int id) {
        beginTransaction();
        TypedQuery<ClinicService> typedQuery = entityManager.createQuery("select s from ClinicService s where s.id = :id", ClinicService.class);
        typedQuery.setParameter("id", id);
        commitTransaction();
        return typedQuery.getSingleResultOrNull();
    }


}
