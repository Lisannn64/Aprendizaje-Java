package Estructuras;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Scanner;

public class Arrys {
    public static void main(String args[]) {

        //ARAYS (estáticos)
        //Declarar y crear:
        int[] numeros = new int[10];
        System.out.println(numeros);

        String[] nombres = {"Lisandro", "Luciana", "Renata"};



        //Acceder al dato por indice:
        System.out.println(nombres[2]);

        System.out.println(new String[2] [0]);


        //modificación

        numeros[0] = 1;
        numeros[1] = 20;

        System.out.println(numeros[1]);


        System.out.println(nombres[0]);
        nombres[0] = "Ruben";

        System.out.println(nombres[0]);








    }
}
