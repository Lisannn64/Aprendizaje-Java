package Polymorphism;

public class ClaseGreeter {
    public static void main(String[] args) {

        // 4. Crea una clase Greeter con dos métodos greet(): uno que salude con “Hello”, y otro que reciba un nombre y salude con “Hello, [nombre]”.

        Greeter greeter = new Greeter();
        greeter.greet();
        greeter.greet("Lisandro");

    }
    public static class Greeter {
        public void greet() {
            System.out.println("Hola, bienvenido ");
        }

        public void greet(String name) {
            System.out.println("Hola, bienvenido " + name);
        }
    }
}
