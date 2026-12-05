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

    public static int mainMenu(){
        System.out.println("====== Controle de cursos ======");
        System.out.println("~~~ Escolha um gerenciamento ~~~");
        System.out.println("1. Gerenciar cursos");
        System.out.println("2. Gerenciar alunos");
        System.out.println("3. Gerenciar matrículas");
        System.out.println("4. Relatório de engajamento");
        System.out.println("0. Sair");

        return Utilities.readInt(0, 4, "Opção de gerenciamento ...: ");
    }
}

/*
catch (Exception e) {
    if (em.getTransaction().isActive())
        em.getTransaction().rollback();
    e.printStackTrace();
}
*/