package Excepciones;

public class Finaly {
    public static void main(String[] args) {

        // 5. Escribe un programa con un bloque finally que se ejecute siempre, haya o no error.

        try {
            System.out.println("Esto es una prueba de try ");
        } catch (Exception ex) {
        } finally {
            System.out.println("Fin del try");
        }
    }
}
