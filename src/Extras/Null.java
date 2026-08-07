package Extras;

public class Null {

    public static void main(String[] args) {

        // 1. Crea una variable de tipo String inicializada como null y verifica que no esté vacía antes de usarla.

        String palabra = null;

        if (palabra != null) {
            System.out.println(palabra.isEmpty());
        } else {
            System.out.println("La variable es null.");
        }
    }


}
