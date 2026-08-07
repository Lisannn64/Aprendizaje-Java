package Polymorphism;

public class ClaseMostrarAnimal {
    public static void main(String[] args) {

        // 7. Crea una función showAnimalType(Animal animal) que imprima el tipo de animal.
        // Pasa diferentes subclases (Dog, Cat, Horse) para que cada una imprima su tipo con su propio getType() sobrescrito.
        Dog dog = new Dog();
        Cat cat = new Cat();
        Horse horse = new Horse();
        Animal animal = new Animal();


        mostrarAnimal(dog);
        mostrarAnimal(cat);
        mostrarAnimal(horse);

    }

    public static class Animal{
        public void getType(){
            System.out.println("Este animal ");
        }
    }
    public static void mostrarAnimal(Animal animal){

        animal.getType();


    }
    public static class Dog extends Animal{
        public void getType(){
            System.out.println("Este es un Perro ");
        }
    }
    public static class Cat extends Animal{
        public void getType() {
            System.out.println("Este es un gato ");
        }

    }
    public static class Horse extends Animal{
        public void getType() {
            System.out.println("Este es un caballo ");
        }
    }


}
