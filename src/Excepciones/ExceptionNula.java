package Excepciones;

public class ExceptionNula {
    public static void main(String[] args) {

        // 3. Crea una variable String nula e intenta imprimir su longitud. Maneja el NullPointerException.

        String persona = null;

        try {
            System.out.println(persona.length());
        } catch (NullPointerException e) {
            System.out.println("Error, valor nulo de String");
        }finally {
            System.out.println("Final");
        }

    }
}
