package Abstracción;

import java.util.ArrayList;

public class InterfazMovable {
    public static void main(String[] args) {

        // 6. Crea una interfaz Movable con el método move().
        //  Haz que las clases Car y Robot implementen ese método con comportamientos diferentes.
        ArrayList<Movable> figuras = new ArrayList<>();
        figuras.add(new Car());
        figuras.add(new Robot());

        figuras.forEach(objetos -> objetos.move());
    }
    interface Movable{
        void move();
    }

    public static class Car implements Movable{
        @Override
        public void move() {
            System.out.println("El auto se está moviendo ");
        }
    }
    public static class Robot  implements Movable{
        @Override
        public void move() {
            System.out.println("El robot se está moviendo ");
        }
    }
}
