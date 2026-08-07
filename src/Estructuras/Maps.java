package Estructuras;

import java.util.HashMap;

public class Maps {
    public static void main(String[] args) {

        //diccionarios. Manejo de clave - valor (ejemplo de un numero de telefono, clave:Integer(numero de telefono) valor:String(contacto)

        HashMap<Integer, String> numero = new HashMap<>();


        // añadir elementos al diccionario con .put

        numero.put(1173600760, "Lisandro");

        System.out.println(numero);

        // acceder a los datos de un diccionario con .get

        System.out.println(numero.get("Lisandro"));
        System.out.println(numero.get(1173600760));

        //Como encontrar las claves  de un diccionario para que no de null... con .containsKey() o con valor containsValue()


        System.out.println(numero.containsKey(1173600760));
        System.out.println(numero.containsValue("Lisandro"));

        System.out.println(numero.containsValue(1173600760));
        System.out.println(numero.containsKey("Lisandro"));

        System.out.println(numero.values());
        System.out.println(numero.keySet());
    }
}
