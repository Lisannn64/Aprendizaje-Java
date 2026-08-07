package Extras;

public class ExtraGlobal {

    static String message = "Esto es un mensaje global ";

    public static void main(String[] args) {

        // 4. Crea una variable global message y otra local message dentro del método main(). Muestra ambas.

        String message = "Esto es un mensaje local";
        System.out.println(message);

        System.out.println(ExtraGlobal.message);

    }
}
