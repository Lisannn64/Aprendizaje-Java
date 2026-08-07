package Extras;

import java.util.Scanner;

public class ExtraScanner {


    public static void main(String[] args) {


        // 2. Escribe un programa que lea el nombre y edad del usuario usando Scanner.

        Scanner sc = new Scanner(System.in);

        System.out.println("Introduce el nombre del usuario: ");
        String nombre = sc.nextLine();

        System.out.println("Ahora introduce tu edad: ");
        int edad = sc.nextInt();

        System.out.println("El usuario es: " + nombre + " de edad: " + edad);


    }


}
