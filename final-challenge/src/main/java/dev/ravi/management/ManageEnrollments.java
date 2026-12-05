package dev.ravi.management;

import dev.ravi.Utilities;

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
}
