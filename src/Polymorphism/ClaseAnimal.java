package Polymorphism;

import java.util.ArrayList;

public class ClaseAnimal {
    public static void main(String[] args) {

        // 1. Crea una clase Animal con el método makeSound().
        //  Luego crea subclases Dog, Cat y Cow que sobrescriban ese método con sonidos diferentes. Llama al método desde una lista de Animal.

        animales.add(new Dog());
        animales.add(new Cat());
        animales.add(new Cow());

        for (Animal animal : animales) {
            animal.makeSound();
        }

    }

    public static ArrayList<Animal> animales = new ArrayList<>();


    public static class Animal {
        public void makeSound() {
            System.out.println("Hace un sonido. ");
        }
    }

    public static class Dog extends Animal {
        public void makeSound() {
            System.out.println("Guau ");
        }
    }

    public static class Cat extends Animal {
        public void makeSound() {
            System.out.println("Miau ");
        }
    }

    public static class Cow extends Animal {
        public void makeSound() {
            System.out.println("Muuu ");
        }
    }
}