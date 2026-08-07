package Abstracción;

import java.util.ArrayList;

public class AbstractaAnimal {
    public static void main(String[] args) {

        // 3. Define una clase abstracta Animal con el método makeSound().
        //  Implementa Dog y Cat para que hagan sonidos distintos.
        //  Crea un array de Animal para mostrar polimorfismo.

        ArrayList<Animal> animals = new ArrayList<>();

        animals.add(new Dog());
        animals.add(new Cat());

        animals.forEach(animal -> animal.makeSound());
        animals.forEach(animal -> System.out.println(animal.getClass()));

    }
    public abstract static class Animal {
        public abstract void makeSound();
    }
    public static class Dog extends Animal {
        public void makeSound() {
            System.out.println("Woof ");
        }
    }
    public static class Cat extends Animal {
        public void makeSound() {
            System.out.println("Miau ");
        }
    }
}
