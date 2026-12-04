package dev.ravi;

import jakarta.persistence.*;

public class Main {
    public static void main(String[] args) {
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("jpa-exercise");
        EntityManager em = emf.createEntityManager();

        try {
            EntityTransaction transaction = em.getTransaction();
            transaction.begin();
            transaction.commit();

            System.out.println("\n=== Conexão bem sucedida! ===\n");
        } finally {
            if(em != null && em.isOpen())
                em.close();
            if(emf != null && emf.isOpen())
                emf.close();
        }
    }
}