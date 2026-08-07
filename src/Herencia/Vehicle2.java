package Herencia;

public class Vehicle2 {
    public static void main(String[] args) {
        // 9. Crea una clase Vehicle y tres subclases: Car, Bike y Truck, cada una con un método describe() sobrescrito.

        var auto = new Car();
        var bici = new Bike();
        var camion = new Truck();

        auto.describe();
        bici.describe();
        camion.describe();


    }

    public static class Vehicle {

        public void describe() {
            System.out.println("Esto es un vehículo");
        }
    }

    public static class Car extends Vehicle {

        @Override
        public void describe() {
            System.out.println("Esto es un auto");
        }
    }

    public static class Bike extends Vehicle {

        @Override
        public void describe() {
            System.out.println("Esto es una bicicleta");
        }
    }

    public static class Truck extends Vehicle {

        @Override
        public void describe() {
            System.out.println("Esto es un camión");
        }
    }


}
