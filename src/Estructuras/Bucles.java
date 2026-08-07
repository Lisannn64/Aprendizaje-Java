package Estructuras;

import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;

public class Bucles {
    public static void main(String[] args){


        //FOR

        //ejemplo for ((comienzo)int (nombre del bucle) index = (indice donde empieza) 0; (hasta:) index <5){}
        for (int index = 0; index < 5; index++){
            System.out.println("Hola mundo");
        }
        //para recorrer sin importar la longitud, se usa el index.lenght

        String[] nombres = {"Lisandro", "Luciana", "Renata", "Pepa", "Mirco", "Fansa"};
        //recorremos la lista

        for (int i = 0; i < nombres.length; i++){

            System.out.println(nombres[i]);

        }


        //recorrer un HashSet... for-each (recorre todo)


        HashSet<String> nombres2 = new HashSet<>();


        nombres2.add("Lisandro");
        nombres2.add("Lisiana");
        nombres2.add("Lisiana");
        nombres2.add("Renata");


        for (String nombres1 : nombres2){
            System.out.println(nombres1);
        }


        //Para recorrer un HashMap/diccionario de clave valor se usa el Map.Entry y convertirlo a un set con entrySet

        HashMap<String, Integer> contacto = new HashMap<>();

        contacto.put("Lisandro", 1173600760);
        System.out.println(contacto);

        contacto.put("Ruben", 1132469231);
        contacto.put("Luciana", 1112344321);
        contacto.put("Renata", 1156780952);

        for(Map.Entry<String, Integer> contactos : contacto.entrySet()){
            System.out.println(contactos);
            //puede usarse el getKey y getValues

        }




    }
}
