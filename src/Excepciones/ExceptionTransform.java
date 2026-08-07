package Excepciones;

public class ExceptionTransform {
    public static void main(String[] args) {

        // 4. Escribe una función que transforma texto a número. Usa try-catch para manejar entradas no válidas (NumberFormatException).

        String numero = "asd";
        try {
            System.out.println(Integer.parseInt(numero));
        } catch (NumberFormatException e) {
            System.out.println(e.getMessage() + "Error al recibir un numero para transformar. ");
        }
        try {
            System.out.println(numero);
        } finally {
            System.out.println("Fin del try");
        }
    }
}
