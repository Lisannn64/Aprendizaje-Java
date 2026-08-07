package Estructuras;

import java.util.HashMap;
import java.util.HashSet;

public class ejerciciosBucles {
    public static void main(String[] args) {



        //1- imprimir los numeros del 1 al 10 usando while

        int numeros = 0;

        while (numeros <=10){
            System.out.println(numeros);
            numeros++;
        }

        //2- Usa do-while para mostrar todos los valores de un arraylist

        int contador = (6);
        do {
            System.out.println(contador);
            contador--;
        } while(contador > 3);


        //3- imprimir los multiplos de 5 del 1 al 50 usando for


        for (int i = 0; i <= 50; i++){

            if(i%5==0) {
                System.out.println(i);
            }
        }

        //4-Recorre un array de 5 numeros e imprime la suma total


        int suma = 0; //inicializo la suma

        int[] array = {1, 3, 12, 9};
        for(int i = 0; i < array.length; i++){

            System.out.println(suma += array[i]);

        }

        //5-Usa un for para recorrer un array y mostrar sus valores

        for (int f = 0; f < array.length; f++){
            System.out.println(array[f]);
        }



        //6- usa un for-each para recorrer un HashSet y un HashMap


        //recorrer un HashSet
        HashSet<String> nombres = new HashSet<>();


        nombres.add("Lisandro");
        nombres.add("Lisiana");
        nombres.add("Lisiana");
        nombres.add("Renata");

        for (String nombre : nombres){
            System.out.println(nombre);
        }

        //recorrer un HashMap


        HashMap<String, Integer> contacto = new HashMap<>();

        contacto.put("Lisandro", 1173600760);
        contacto.put("Ruben", 1132469231);
        contacto.put("Luciana", 1112344321);
        contacto.put("Renata", 1156780952);


        for (HashMap.Entry<String, Integer> contactos : contacto.entrySet()){
            System.out.println(contactos);
        }

        //7- impriimir los numeros del 10 al 1 con un bucle for

        for (int i = 10; i > 0 ; i--){
            System.out.println(i);
        }

        //8- usa continue para saltar los multiplos de 3 del 1 al 20


        for(int multiplos = 0; multiplos <= 20 ; multiplos++){
            if(multiplos % 3 == 0){
                continue;
            }
            System.out.println(multiplos);
        }

        //9- usa un break para detener un bucle cuando encuentres un numero negativo en un array

        int[] numerosarray = {0, 2, 4, -1, 9};

        for (int numero : numerosarray){
            if(numero <0) {break;}
            System.out.println(numero);
        }

        //10- crear un programa que calcule el factorial de un numero dado
        int sumas = 1;

        for (int numero = 5; numero != 0 ; numero--){

            System.out.println(sumas*= numero);



        }





    }
}
