package dev.ravi;

import java.util.List;
import dev.ravi.model.*;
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
            System.out.println();
            
            while(true){
                switch(mainMenu()){
                    case 1:{
                        manageCourses(em);
                        break;
                    }
                    // case 2:{
                    //     manageStudents(em);
                    //     break;
                    // }
                    // case 3:{
                    //     manageEnrollments(em);
                    //     break;
                    // }
                    // case 4:{
                    //     engagementReport(em);
                    //     break;
                    // }
                    case 0:{
                        exit(emf, em);
                        break;
                    }
                    default:{
                        System.out.println("\nErro ao escolher gerenciamento!");
                        exit(emf, em);
                        break;
                    }
                }
                
                System.out.println("\n\n\n");
            }
        } finally {
            if(em != null && em.isOpen())
                em.close();
            if(emf != null && emf.isOpen())
                emf.close();
        }
    }

    public static int mainMenu(){
        System.out.println("\n====== Controle de cursos ======");
        System.out.println("~~~ Escolha um gerenciamento ~~~");
        System.out.println("1. Gerenciar cursos");
        System.out.println("2. Gerenciar alunos");
        System.out.println("3. Gerenciar matrículas");
        System.out.println("4. Relatório de engajamento");
        System.out.println("0. Sair");

        int op = Utilities.readInt(0, 4, "Opção de gerenciamento ...: ");
        System.out.println();
        return op;
    }

    public static int manageCourseMenu(){
        System.out.println("\n=== Gerenciamento de cursos ===");
        System.out.println("~~~ Escolha uma ação ~~~");
        System.out.println("1. Cadastrar um curso");
        System.out.println("2. Listar cursos");
        System.out.println("3. Buscar cursos");
        System.out.println("0. Voltar");

        int op = Utilities.readInt(0, 3, "Ação ......: ");
        System.out.println();
        return op;
    }

    public static void manageCourses(EntityManager em){
        while (true) {
            switch(manageCourseMenu()){
                case 1:{
                    String name;
                    String description;
                    Integer courseHours;
                    System.out.println("= Cadastrar um curso =");
                    System.out.println("Insira os dados do novo curso:");
                    System.out.print("  Nome ..................: ");
                    name = Utilities.scan.nextLine();
                    System.out.print("  Descrição .............: ");
                    description = Utilities.scan.nextLine();
                    courseHours = Utilities.readInt(0, 20000, "  Carga horária (h) .....: ");
    
                    Courses newCourse = new Courses(name, description, courseHours);
    
                    EntityTransaction trans = em.getTransaction();
                    try {
                        trans.begin();
                        em.persist(newCourse);
                        trans.commit();
                    } catch (Exception e) {
                        if (trans.isActive())
                            trans.rollback();
                        e.printStackTrace();
                    }
    
                    break;
                }
                case 2:{
                    List<Courses> foundCourses = em
                            .createQuery("SELECT c FROM Courses c", Courses.class)
                            .getResultList();
    
                    System.out.println("= Listar cursos =");
                    if(foundCourses.size() == 0){
                        System.out.println("Não foram encontrados quaisquer cursos.");
                        break;
                    }
    
                    System.out.println("Cursos encontrados (" + foundCourses.size() + "): ");
                    foundCourses.forEach(c -> {
                        c.printCourse();
                        System.out.println();
                    });
                
                    break;
                }
                case 3:{
                    String toSearch = null;
                    System.out.println("= Buscar cursos =");
                    System.out.println("Insira o nome (ou parte deste) do curso a buscar");
                    System.out.print("......: ");
                    toSearch = Utilities.scan.nextLine();
    
                    List<Courses> searchedCourses = em
                            .createQuery(
                                "SELECT c FROM Courses c WHERE LOWER(c.name) LIKE :toSearch", 
                                Courses.class
                            )
                            .setParameter("toSearch", "%" + toSearch + "%")
                            .getResultList();
                    
                    if(searchedCourses.size() == 0){
                        System.out.println("Não foram encontrados quaisquer cursos com nome similar ao buscado.");
                        break;
                    }
    
                    System.out.println("Cursos encontrados (" + searchedCourses.size() + "): ");
                    searchedCourses.forEach(c -> {
                        c.printCourse();
                        System.out.println();
                    });
    
                    break;
                }
                case 0:{
                    return;
                }
                default:{
                    System.out.println("\nErro ao escolher ação!");
                    return;
                }
            }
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