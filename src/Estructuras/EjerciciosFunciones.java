package Estructuras;

import java.sql.Array;
import java.sql.SQLOutput;
import java.util.ArrayList;
import java.util.Arrays;

public class EjerciciosFunciones {
    public static void main(String[] args) {

        //1- crear una funcion que imprima "te doy la bienvenida"

        mensaje();

        //2- crear una funcion que reciba un nombre como parametro y salude a esa persona

        saludo("Lisandro");

        //3- crear una funcion que reciba dos numeros enteros y que imprima la resta

        System.out.println(resta(3, 5));

        //4- Crear una funcion que calcule el cuadrado de un numero

        System.out.println("El cuadrado del numero es: " + cuadrado(5));


        //5- crear una funcion que reciba un numero y decir que si es par o impar

        System.out.println(pares(-10));


        //6- crear una funcion que diga si es mayor de edad con true si es mayor de edad, o false si no lo es.

        System.out.println(mayor(18));


        //7- Crear una funcion que reciba una cadena  y retorne su longitud

        System.out.println(cadena("123"));


        //8- crea un método que reciba un array de enteros, calcular su media y lo retorna

        int[] listaNumeros = {1, 5, 2, 5};

        System.out.println(arraysnum(listaNumeros));

        //9-Escribir una funcion que reciba un numero y retorne su factorial

        System.out.println(factorial(33));


        //10- escribir una funcion que reciba una ArrayList<String> y la recorra mostrando cada elemento


        ArrayList<String> listaPalabras = new ArrayList();

        listaPalabras.add("Hola gente ");
        listaPalabras.add("Pradito comeme los dos huevos ");
        listaPalabras.add("Hola mi luuuu, te amo ♥ ");

        cadena(listaPalabras);


    }

    public static void mensaje(){
        System.out.println("Te doy la bienvenida ");
    }

    public static void saludo(String persona){
        System.out.println("Hola, te saludo " + persona);
    }

    public static int resta(int numero1, int numero2){
        System.out.println(("La resta entre " + numero1 + " y " + numero2 + " es: "));
        return  numero1 - numero2;
    }

    public static int cuadrado(int numero1){
        System.out.printf("La cadena tiene la longitud de: ");
        return (numero1*numero1);
    }

    public static String pares (int numero1){
        if (numero1 % 2 == 0){
            return "Es un numero par";
        } else {
            return "Es un numero impar ";

        }
    }
    public static boolean mayor (int numero1){
        if (numero1 >= 18){
            return true;
        }else{
            return false;
        }
    }


    public static int cadena(String palabras){
        System.out.println("Esta cadena tiene un total de palabras de: ");
        return palabras.length();
    }





    public static int arraysnum(int[] numeros){

        int media = 0;

        for (int numero : numeros){

            media += numero;
        }
        return media/numeros.length;
    }
    //otra forma de resolverlo era: ArrayList<Integer> numeros = new ArrayList<>(Arrays.asList(1, 5, 2, 5));
    //
    //System.out.println(arraysnum(numeros));


    public static int factorial(int numeroF){
        int numeroFactorial = 1;

        for (int i = numeroF; i != 0; i--){
            numeroFactorial *= i;
        }
        return numeroFactorial;

    }


    public static void cadena(ArrayList<String> lista){
        for (String palabra : lista){
            System.out.println(palabra);
        }
    }





}





