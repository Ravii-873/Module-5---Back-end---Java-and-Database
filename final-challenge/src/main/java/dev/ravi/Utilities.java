package dev.ravi;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Utilities {
    public static Scanner scan = new Scanner(System.in);

    // Do not use min = Integer.MIN_VALUE
    public static int readInt(int min, int max, String message){
        int read = Integer.MIN_VALUE;

        while(read < min || read > max){
            try {
                System.out.print(message);
                read = scan.nextInt();
    
                if(read < min || read > max)
                    System.out.println("INVÁLIDO! Insira inteiro de " + min + " a " + max + ". Tente novamente.\n");
            } catch (InputMismatchException e) {
                System.out.println("Entrada inválida. São aceitos inteiros de " + min + " a " + max + ". Tente novamente.\n");
            } finally {
                scan.nextLine();
            }
        }

        return read;
    }

    // Do not use min = Long.MIN_VALUE
    public static Long readInt(Long min, Long max, String message){
        Long read = Long.MIN_VALUE;

        while(read < min || read > max){
            try {
                System.out.print(message);
                read = scan.nextLong();
    
                if(read < min || read > max)
                    System.out.println("INVÁLIDO! Insira inteiro de " + min + " a " + max + ". Tente novamente.\n");
            } catch (InputMismatchException e) {
                System.out.println("Entrada inválida. São aceitos inteiros de " + min + " a " + max + ". Tente novamente.\n");
            } finally {
                scan.nextLine();
            }
        }

        return read;
    }    
}
