package Extras;

import java.util.InputMismatchException;
import java.util.Scanner;

public class ExtraImport {
    public static void main(String[] args) {

        // 5. Usa import java.util.Scanner; para leer un número y mostrar si es positivo o negativo.

        Scanner sc = new Scanner(System.in);

        System.out.println("Ingrese un numero: ");

        try {
            int a = sc.nextInt();

            if (a < 0){
                System.out.println("Numero negativo ");
            } else{
                System.out.println("Numero positivo ");
            }
        }catch (InputMismatchException e){
            System.out.println("Error, se espera un numero. ");
        }


    }
}
