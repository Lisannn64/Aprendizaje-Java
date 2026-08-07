package Extras;

public class ExtraStatic {
    public static void main(String[] args) {

        // 6. Declara una variable static en una clase y accede a ella desde main() sin crear un objeto.

        System.out.println(Prueba.numero);
    }

    public static class Prueba {
        static int numero = 64;
    }
}
