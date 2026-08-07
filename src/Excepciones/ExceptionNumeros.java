package Excepciones;

public class ExceptionNumeros {
    public static void main(String[] args) {

        // 1. Divide dos números almacenados en dos variables. Maneja la división por cero con try-catch.

        int[] numeros = {10, 20};

        for (int numero : numeros) {
            try {

                var resultado1 = (numero * 0);
                System.out.println(resultado1);

            } catch
            (ArithmeticException e) {
                System.out.println(e.getMessage());
            } finally {
                System.out.println("Fin del primer Try ");
            }

        }
    }
}
