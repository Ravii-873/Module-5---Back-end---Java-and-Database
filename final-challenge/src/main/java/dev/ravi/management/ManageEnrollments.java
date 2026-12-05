package dev.ravi.management;

import dev.ravi.model.*;
import dev.ravi.Utilities;
import jakarta.persistence.*;
import java.util.List;

public class ManageEnrollments {
    public static int manageEnrollmentsMenu(){
        System.out.println("\n=== Gerenciamento de matrículas ===");
        System.out.println("~~~ Escolha uma ação ~~~");
        System.out.println("1. Matricular aluno em um curso");
        System.out.println("2. Listar matrículas");
        System.out.println("0. Voltar");

        int op = Utilities.readInt(0, 2, "Ação ......: ");
        System.out.println();
        return op;
    }

    public static void manageEnrollments(EntityManager em){
        while(true){
            switch(manageEnrollmentsMenu()){
                case 1:{
                    System.out.println("= Matricular aluno em um curso =\n");
                    int qttStudents = ManageStudents.studentsList(em).size();
                    int qttCourses = ManageCourses.coursesList(em).size();
                    
                    if(qttStudents == 0 && qttCourses == 0)
                        System.out.println("Não há alunos nem cursos cadastrados; portanto, não é possível realizar matrículas.\n");
                    else if(qttStudents == 0)
                        System.out.println("Não há alunos cadastrados; portanto, não é possível realizar matrículas.\n");
                    else if(qttCourses == 0)
                        System.out.println("Não há cursos cadastrados; portanto, não é possível realizar matrículas.\n");
                    if(qttStudents == 0 || qttCourses == 0)
                        break;

                    Students student = ManageStudents.fetchStudent(em);
                    System.out.println();
                    Courses course = ManageCourses.fetchCourse(em);
                    System.out.println();

                    Enrollments enrollment = new Enrollments(student, course);
                    EntityTransaction trans = em.getTransaction();
                    try {
                        trans.begin();
                        em.persist(enrollment);

                        System.out.println("[ Matrícula realizada com sucesso! ]");
                        enrollment.printEnrollment();

                        trans.commit();
                    } catch (Exception e) {
                        if (trans.isActive())
                            trans.rollback();
                        e.printStackTrace();
                    }

                    break;
                }
                case 2:{
                    listEnrollments(em);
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

    public static List<Enrollments> enrollmentsList(EntityManager em){
        return em
            .createQuery("SELECT e FROM Enrollments e", Enrollments.class)
            .getResultList();
    }
    
    public static List<Enrollments> listEnrollments(EntityManager em){
        List<Enrollments> foundEnrollments = enrollmentsList(em);

        System.out.println("= Listar matrículas =");
        if(foundEnrollments.size() == 0){
            System.out.println("Não foram encontrados quaisquer matrículas.");
            return foundEnrollments;
        }
        
        System.out.println("Matrículas encontrados (" + foundEnrollments.size() + "): ");
        foundEnrollments.forEach(c -> {
            c.printEnrollment();
            System.out.println();
        });

        return foundEnrollments;
    }
}
