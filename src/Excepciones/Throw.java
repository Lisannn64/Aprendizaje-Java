package Excepciones;

public class Throw {
    public static void main(String[] args) {

        // 6. Usa throw para lanzar un IllegalArgumentException si un número introducido es negativo.
        int positivo = -5;

        if (positivo < 0) {

            throw new IllegalArgumentException("Debe ser un numero positivo ");

        } else {
            System.out.println(positivo);
        }
    }
}
