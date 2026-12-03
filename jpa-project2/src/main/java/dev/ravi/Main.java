package dev.ravi;

import jakarta.persistence.*;

public class Main {
    public static void main(String[] args) {
        EntityManagerFactory entityManagerFactory = Persistence.createEntityManagerFactory("jpa-project2");
        EntityManager entityManager = entityManagerFactory.createEntityManager();

        try {
            EntityTransaction transaction = entityManager.getTransaction();
            
            transaction.begin();
            transaction.commit();

            System.out.println("======= CONEXÃO BEM SUCEDIDA ========");
        } finally {
            if(entityManager != null && entityManager.isOpen())
                entityManager.close();
            if(entityManagerFactory != null && entityManagerFactory.isOpen())
                entityManagerFactory.close();
        }
    }
}