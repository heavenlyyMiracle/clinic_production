package uz.dentalclinic.service;

import uz.dentalclinic.dao.ClinicServiceDAO;
import uz.dentalclinic.entity.ClinicService;

import java.util.List;

public class ClinicServiceManager {

    private final ClinicServiceDAO serviceDao = new ClinicServiceDAO();


    public void save(ClinicService service) {
        serviceDao.save(service);
    }


    public void update(ClinicService service) {
        serviceDao.update(service);
    }

    public void delete(ClinicService service) {
        serviceDao.delete(service);
    }

    public List<ClinicService> getAll() {
        return serviceDao.findAll();
    }

    public ClinicService getById(int id) {
        return serviceDao.findById(id);
    }



}
