package Estructuras;

import java.util.ArrayList;

public class Listas {
    public static void main(String[] args) {

        //ARRAY LIST (dinámicos)

        //Para inicializar una arraylist puede tomarse de referencia "nombres": ArrayList nombres = new ArrayList<tipo de dato>;
        ArrayList<String> nombres = new ArrayList<String>();

        //Otra forma de crearlas es... var numeros = new ArrayList<Integer(equivalente en objeto de int)>();


        var numeros = new ArrayList<Integer>();

        //tamaño de la ArrayList:

        System.out.println(nombres.size());


        //añadir elementos a la ArrayList:

        nombres.add("Lisandro ");

        System.out.println(nombres.size());

        //Como acceder a los elementos:

        System.out.println(nombres.getFirst());


        //Modificar los elementos

        nombres.set(0, "Ruben");
        System.out.println(nombres.get(0));


        //Eliminar elementos

        nombres.remove(0);
        System.out.println(nombres);


        //Buscar elementos

        System.out.println(nombres.contains("Lisandro"));

        nombres.add(0, "Lisandro");
        nombres.add("Luciana");

        System.out.println(nombres.contains(0));
        System.out.println(nombres.contains("Luci"));
        System.out.println(nombres.contains("Luciana"));


        //Limpiar arraylist

        nombres.clear();

        System.out.println(nombres);
        System.out.println(nombres.isEmpty());


    }
}
