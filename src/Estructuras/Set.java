package Estructuras;

import java.util.HashSet;

public class Set {
    public static void main(String[] args) {

        //Sets, no permiten datos duplicados


        //añadir elementos al set


        HashSet<String> nombres = new HashSet<>();


        nombres.add("Lisandro");
        nombres.add("Lisiana");
        nombres.add("Lisiana");
        nombres.add("Renata");

        System.out.println(nombres.contains("Lis"));
        System.out.println(nombres);

        System.out.println(nombres.size());
    }
}
