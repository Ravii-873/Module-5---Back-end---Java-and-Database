package dev.ravi.management;

import dev.ravi.model.Students;
import dev.ravi.Utilities;
import jakarta.persistence.*;
import java.time.LocalDate;
import java.util.List;
import java.util.ArrayList;
import java.util.Collections;

public class ManageStudents {
    public static int manageStudentsMenu(){
        System.out.println("\n=== Gerenciamento de alunos ===");
        System.out.println("~~~ Escolha uma ação ~~~");
        System.out.println("1. Cadastrar um aluno");
        System.out.println("2. Listar alunos");
        System.out.println("3. Buscar alunos por email");
        System.out.println("0. Voltar");

        int op = Utilities.readInt(0, 3, "Ação ......: ");
        System.out.println();
        return op;
    }

    public static void manageStudents(EntityManager em){
        while(true) {
            switch(manageStudentsMenu()){
                case 1:{
                    String name;
                    String email;
                    LocalDate birthdate = null;
                    int year, month, day;

                    System.out.println("= Cadastrar um aluno =");
                    System.out.println("Insira os dados do novo aluno:");
                    System.out.print("  Nome ...................: ");
                    name = Utilities.scan.nextLine();
                    System.out.print("  Email ..................: ");
                    email = Utilities.scan.nextLine();
                    
                    System.out.println("  Data de nascimento ...: ");
                    year = Utilities.readInt(1900, LocalDate.now().getYear(), "    Ano .....: ");
                    month = Utilities.readInt(1, 12, "    Mês .....: ");
                    LocalDate auxDate = LocalDate.of(year, month, 1);
                    day = Utilities.readInt(1, auxDate.lengthOfMonth(), "    Dia .....: ");

                    birthdate = LocalDate.of(year, month, day);

                    Students newStudent = new Students(name, email, birthdate);

                    EntityTransaction trans = em.getTransaction();
                    try {
                        trans.begin();
                        em.persist(newStudent);
                        trans.commit();
                        System.out.println("\n[ Aluno cadastrado com sucesso! ]");
                    } catch (Exception e) {
                        if (trans.isActive())
                            trans.rollback();
                        System.out.println("\n[ Erro ao cadastrar aluno! ]");
                        e.printStackTrace();
                    }

                    break;
                }
                case 2:{
                    listStudents(em);
                    break;
                }
                case 3:{
                    String toSearch = null;
                    System.out.println("= Buscar alunos por email =");
                    System.out.println("Insira o email (ou parte deste) do aluno a buscar");
                    System.out.print("......: ");
                    toSearch = Utilities.scan.nextLine();
    
                    List<Students> searchedStudents = em
                            .createQuery(
                                "SELECT s FROM Students s WHERE LOWER(s.email) LIKE :toSearch", 
                                Students.class
                            )
                            .setParameter("toSearch", "%" + toSearch + "%")
                            .getResultList();
                    
                    if(searchedStudents.size() == 0){
                        System.out.println("Não foram encontrados quaisquer alunos com email similar ao buscado.");
                        break;
                    }
    
                    System.out.println("Alunos encontrados (" + searchedStudents.size() + "): ");
                    searchedStudents.forEach(c -> {
                        c.printStudent();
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

    public static List<Students> studentsList(EntityManager em){
        return em
                .createQuery("SELECT s FROM Students s", Students.class)
                .getResultList();
    }

    public static List<Students> listStudents(EntityManager em){
        List<Students> foundStudents = studentsList(em);
        
        System.out.println("= Listar alunos =");
        if(foundStudents.size() == 0){
            System.out.println("Não foram encontrados quaisquer alunos.");
            return foundStudents;
        }
        
        System.out.println("Alunos encontrados (" + foundStudents.size() + "): ");
        foundStudents.forEach(c -> {
            c.printStudent();
            System.out.println();
        });

        return foundStudents;
    }

    public static Students fetchStudent(EntityManager em){
        System.out.println("== Selecionar aluno ==");
        List<Students> fetched = ManageStudents.listStudents(em);

        ArrayList<Long> ids = new ArrayList<>();
        for(int i=0; i<fetched.size(); i++)
            ids.add(fetched.get(i).getId());
        Collections.sort(ids);

        Long selectedId = null;
        while(true){
            selectedId = Utilities.readInt(ids.get(0), ids.getLast(),
                    "Insira o ID do aluno a selecionar: ");
            if(ids.contains(selectedId))
                break;
            else
                System.out.println("Este ID não está cadastrado. Tente novamente.\n");
        }

        Students selectedStudent = null;
        for(int i=0; i<fetched.size(); i++)
            if(fetched.get(i).getId() == selectedId){
                selectedStudent = fetched.get(i);
                break;
            }
            
        return selectedStudent;
    }
}
