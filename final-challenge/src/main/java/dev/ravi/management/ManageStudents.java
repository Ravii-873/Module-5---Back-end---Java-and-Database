package dev.ravi.management;

import dev.ravi.model.Students;
import dev.ravi.Utilities;
import jakarta.persistence.*;
// import java.util.List;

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
                    break;
                }
                case 2:{
                    break;
                }
                case 3:{
                    break;
                }
                case 0:{
                    break;
                }
                default:{
                    System.out.println("\nErro ao escolher ação!");
                    return;
                }
            }
        }
    }
}
