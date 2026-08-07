package Abstracción;

import java.util.ArrayList;

public class InterfacesDistintas {
    public static void main(String[] args) {

        // 8. Crea dos interfaces Flyable y Swimmable.
        // Crea una clase Duck que implemente ambas interfaces y muestre cómo puede volar y nadar.
        Duck pato = new Duck();
        pato.fly();
        pato.swim();
    }

    interface  Flyable {
        void fly();
    }
    interface  Swimable {
        void swim();
    }
    public static class Duck implements Flyable, Swimable {
        @Override
        public void fly() {
            System.out.println("Este pato puede  volar ");
        }
        @Override
        public void swim() {
            System.out.println("Este pato puede nadar ");
        }
    }
}
