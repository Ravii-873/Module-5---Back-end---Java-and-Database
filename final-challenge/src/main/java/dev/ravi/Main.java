package dev.ravi;

import jakarta.persistence.*;

public class Main {
    public static void exit(EntityManagerFactory emf, EntityManager em){
        if(em != null && em.isOpen())
            em.close();
        if(emf != null && emf.isOpen())
            emf.close();

        Utilities.scan.close();

        System.out.println("=== Obrigado por utilizar! ===");
        System.exit(0);
    }

    public static void main(String[] args) {
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("final-challenge");
        EntityManager em = emf.createEntityManager();

        try {
            // Transactions code block
        } finally {
            if(em != null && em.isOpen())
                em.close();
            if(emf != null && emf.isOpen())
                emf.close();
        }
    }
}

/*
catch (Exception e) {
    if (em.getTransaction().isActive())
        em.getTransaction().rollback();
    e.printStackTrace();
}
*/