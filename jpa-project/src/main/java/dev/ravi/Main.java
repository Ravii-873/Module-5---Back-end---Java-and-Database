package dev.ravi;

import java.util.List;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;

public class Main {
    public static void main(String[] args) {
        EntityManagerFactory entityManagerFactory = Persistence.createEntityManagerFactory("jpa-project");
        EntityManager entityManager = entityManagerFactory.createEntityManager();

        try {
            EntityTransaction transaction = entityManager.getTransaction();
            
            transaction.begin();
            transaction.commit();

            List<Object[]> l = entityManager.createNativeQuery("SELECT * FROM employees WHERE salary > 55000").getResultList();
            for(Object[] row : l){
                Object id = row[0];
                Object name = row[1];
                Object title = row[2];
                Object salary = row[3];
                Object hireDate = row[4];

                System.out.println("\n==========");
                System.out.printf("%-9s : ", "Id");
                System.out.println(id);
                System.out.printf("%-9s : ", "Name");
                System.out.println(name);
                System.out.printf("%-9s : ", "Title");
                System.out.println(title);
                System.out.printf("%-9s : ", "Salary");
                System.out.println(salary);
                System.out.printf("%-9s : ", "Hire date");
                System.out.println(hireDate);
                System.out.println("==========\n");
            }

            System.out.println("======= CONEXÃO BEM SUCEDIDA ========");
        } finally {
            if(entityManager != null && entityManager.isOpen())
                entityManager.close();
            if(entityManagerFactory != null && entityManagerFactory.isOpen())
                entityManagerFactory.close();
        }

    }
}