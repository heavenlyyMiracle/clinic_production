package uz.dentalclinic.dao;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

public abstract class PersistenceUtil {


    protected  EntityManagerFactory entityManagerFactory =
            Persistence.createEntityManagerFactory("clinic");

    protected EntityManager entityManager =
            entityManagerFactory.createEntityManager();

    public void beginTransaction() {
        entityManager.getTransaction().begin();
    }

    public void commitTransaction() {
        entityManager.getTransaction().commit();
    }



}
