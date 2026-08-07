package Estructuras;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;

public class EjerciciosEstructuras {
    public static void main(String[] args) {

        //1- Crear un array con 5 valores e imprimir su longitud

        String[] nombre = new String[5];
        nombre[0] = "Lisandro";
        nombre[1] = "Ruben";
        nombre[2] = "Luciana";
        nombre[3] = "Luiz";
        nombre[4] = "Luciana";

        System.out.println(nombre.length);


        //FORMA OPTIMA:

        String[] nombre2 = {"Lisandro", "Ruben", "Luciana", "Luiz", "Renata"};

        System.out.println(nombre2.length + " " + Arrays.toString(nombre2));

        System.out.println(Arrays.toString(nombre2));



        //2 - Modificar uno de los valores del Array e imprimir el valor del indice antes y después de modificarlo

        System.out.println(nombre2[1]);

        nombre2[1] = "Nuñez";
        System.out.println(nombre2[1]);


        //3- Crear un ArrayList vacío


        ArrayList<Integer> numeros = new ArrayList<>();



        //4- Añadir 4 valores a la ArrayList y eliminar uno a continuación


        numeros.add(123);
        numeros.add(321);
        numeros.add(42);
        numeros.add(64);
        System.out.println(numeros);

        numeros.remove(1);
        System.out.println(numeros);



        //5- Crear un HashSet con 2 valores diferentes


        HashSet<String> nombres3 = new HashSet<>();
        nombres3.add("Lisandro");
        nombres3.add("Ruben");
        System.out.println(nombres3);

        nombres3.add("Luciana");
        System.out.println(nombres3);


        //6-Añadir un nuevo valor repetido y otro sin repetir al HashSet

        nombres3.add("Lisandro");
        nombres3.add("Renata");
        System.out.println(nombres3);


        //7- Eliminar uno de los elementos del HashSet

        nombres3.remove("Ruben");
        System.out.println(nombres3);


        //8- Crear un HashMap donde la clave sea el nombre y el valor el numero de telefono. Añadir 3 contactos

        HashMap<String, Integer> contacto = new HashMap<>();

        contacto.put("Lisandro", 1173600760);
        System.out.println(contacto);

        contacto.put("Ruben", 1132469231);
        contacto.put("Luciana", 1112344321);
        contacto.put("Renata", 1156780952);

        System.out.println(contacto);


        //9- Modificar uno de los elementos y eliminar otro


        contacto.replace("Lisandro", 1198761234);
        System.out.println(contacto);
        contacto.remove("Lisandro");
        System.out.println(contacto);


        //10- Dado un Array, transformarlo en un ArrayList, a continuación en un HashSet y finalmente en unHashMap con clave y valor iguales


        //si un array es una caja de datos que se almacena...

        //crear un array:
        Integer[] notas = {1, 10, 9, 8, 7, 8, 5};
        System.out.println(notas.getClass());
        //hacerlo arraylist:

        ArrayList<Integer> notas2 = new ArrayList<>();
        System.out.println(notas.getClass());
        notas2.addAll(Arrays.asList(notas));
        System.out.println(notas2);
        System.out.println(notas2.getClass());

        //Transformarlo a HashSet  (de array a hashset) (pero y de arraylist a hashset?)

        HashSet<Integer> notas3 = new HashSet<>();
        notas3.addAll(Arrays.asList(notas));



        System.out.println(notas3.getClass());
        System.out.println(notas3);


        HashMap<Integer, String> notas4 = new HashMap<>();

        notas4.put(1, "Lisandro");
        notas4.put(10, "Ruben");
        notas4.put(9, "Luciana");
        notas4.put(8, "Luiz");
        notas4.put(5, "Luiz");
        notas4.put(7, "Ramon");

        System.out.println(notas4);

        //corrección de la parte final, debían tener el mismo valor, no Ingeter, String

        //FORMA OPTIMA DE HACER UN ARRAY -> ARRAYLIST:

        ArrayList<Integer> notas5 = new ArrayList<>(Arrays.asList(notas)); //la forma que plantee sigue siendo válida

    }
}
