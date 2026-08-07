package Polymorphism;

import java.util.ArrayList;

public class ClaseVehicle {
    public static void main(String[] args) {

        // 5. Crea una clase Vehicle con un método start().
        //  Luego crea Car, Bike y Truck que sobrescriban ese método.
        //   Recorre una lista ArrayList<Vehicle> para llamar a start() en cada uno.
        ArrayList<Vehicle> vehicles = new ArrayList<>();
        vehicles.add(new Car());
        vehicles.add(new Truck());
        vehicles.add(new Bike());

        vehicles.forEach(vehicle -> {vehicle.start();});
    }

    public static class Vehicle {
        public void start() {
            System.out.println("El vehiculo está arrancando ");
        }
    }

    public static class Car extends Vehicle {
        @Override
        public void start() {
            System.out.println("El auto está arrancando ");
        }
    }

    public static class Truck extends Vehicle {
        @Override
        public void start() {
            System.out.println("El camión está arrancando ");
        }
    }

    public static class Bike extends Vehicle {
        @Override
        public void start() {
            System.out.println("La bicicleta está arrancando ");
        }
    }
}
