package Excepciones;

public class Catchs {
    public static void main(String[] args) {

        // 8. Crea un programa con varios bloques catch: uno para ArithmeticException, otro para ArrayIndexOutOfBoundsException.

        int[] cadenaNumeros = {1, 14, 13, 4, 9};

        int numero = 10;

        try {
            System.out.println(numero / 2);
            System.out.println("operación realizada con éxito ");
            System.out.println(cadenaNumeros[9]);
            System.out.println("Cadena ingresada con éxito ");
        } catch (ArithmeticException e) {
            System.out.println("No se puede dividir por 0");
        } catch (ArrayIndexOutOfBoundsException ea) {
            System.out.println("No existe ese índice en el array ");
        } finally {
            System.out.println("Fin del try");
        }
    }
}
