package dev.ravi.management;

import dev.ravi.model.Courses;
import dev.ravi.Utilities;
import jakarta.persistence.*;
import java.util.List;
import java.util.ArrayList;
import java.util.Collections;

public class ManageCourses {
    public static int manageCoursesMenu(){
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
            switch(manageCoursesMenu()){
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
                        System.out.println("\n[ Curso cadastrado com sucesso! ]");
                    } catch (Exception e) {
                        if (trans.isActive())
                            trans.rollback();
                        System.out.println("\n[ Erro ao cadastrar curso! ]");
                        e.printStackTrace();
                    }
    
                    break;
                }
                case 2:{
                    listCourses(em);
                    break;
                }
                case 3:{
                    String toSearch = null;
                    System.out.println("= Buscar cursos =");
                    System.out.println("Insira o nome (ou parte deste) do curso a buscar");
                    System.out.print("......: ");
                    toSearch = Utilities.scan.nextLine();
                    System.out.println();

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

    public static List<Courses> coursesList(EntityManager em){
        return em
                .createQuery("SELECT c FROM Courses c", Courses.class)
                .getResultList();
    }

    public static List<Courses> listCourses(EntityManager em){
        List<Courses> foundCourses = coursesList(em);

        System.out.println("= Listar cursos =");
        if(foundCourses.size() == 0){
            System.out.println("Não foram encontrados quaisquer cursos.");
            return foundCourses;
        }
        
        System.out.println("Cursos encontrados (" + foundCourses.size() + "): ");
        foundCourses.forEach(c -> {
            c.printCourse();
            System.out.println();
        });

        return foundCourses;
    }

    public static Courses fetchCourse(EntityManager em){
        System.out.println("== Selecionar curso ==");
        List<Courses> fetched = ManageCourses.listCourses(em);

        ArrayList<Long> ids = new ArrayList<>();
        for(int i=0; i<fetched.size(); i++)
            ids.add(fetched.get(i).getId());
        Collections.sort(ids);

        Long selectedId = null;
        while(true){
            selectedId = Utilities.readInt(ids.get(0), ids.getLast(),
                    "Insira o ID do curso a selecionar: ");
            if(ids.contains(selectedId))
                break;
            else
                System.out.println("Este ID não está cadastrado. Tente novamente.\n");
        }

        Courses selectedCourse = null;
        for(int i=0; i<fetched.size(); i++)
            if(fetched.get(i).getId() == selectedId){
                selectedCourse = fetched.get(i);
                break;
            }
            
        return selectedCourse;
    }
}
