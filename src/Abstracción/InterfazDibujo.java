package Abstracción;

import java.util.ArrayList;

public class InterfazDibujo {
    public static void main(String[] args) {

        // 4. Crea una interfaz Drawable.
        // Implementa las clases Circle, Square, y Triangle que muestren cómo se dibuja cada figura usando draw().

        ArrayList<Drawable> dibujo = new ArrayList<>();

        dibujo.add(new Circle());
        dibujo.add(new Square());
        dibujo.add(new Triangle());

        dibujo.forEach(figuras -> figuras.draw());
    }

    interface Drawable {
        void draw();
    }

    public static class Circle implements Drawable {
        @Override
        public void draw() {
            System.out.println("Dibujabndo un circulo ");
        }
    }
    public static class Square implements Drawable {
        @Override
        public void draw() {
            System.out.println("Dibujabndo un cuadrado ");
        }
    }
    public static class Triangle implements Drawable {
        @Override
        public void draw() {
            System.out.println("Dibujabndo un triangulo ");
        }
    }
}
