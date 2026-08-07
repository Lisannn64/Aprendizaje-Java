package Herencia;

import java.util.ArrayList;

public class Animales {
    public static void main(String[] args) {

        // 10. Crea un ArrayList<Animal> que contenga instancias de Dog, Cat y Bird. Recorre la lista y llama a makeSound().

        animales.add(new Gato());
        animales.add(new Pajaro());
        animales.add(new Perro());

        for (Animal animal : animales) {
            animal.hacerSonido();
        }
    }

    public static ArrayList<Animal> animales = new ArrayList<>();


    public static class Animal {
        public void hacerSonido() {
            System.out.println("El animal hace un sonido ");
        }
    }

    public static class Perro extends Animal {
        public void hacerSonido() {
            System.out.println("El perro hace Woof ");
        }
    }

    public static class Gato extends Animal {
        public void hacerSonido() {
            System.out.println("El gato hace Miau ");
        }
    }

    public static class Pajaro extends Animal {
        public void hacerSonido() {
            System.out.println("El pajaro hace Pio Pio ");
        }
    }
}

