package Abstracción;

import java.util.ArrayList;

public class AbstractAppliance {
    public static void main(String[] args) {

        // 7. Crea una clase abstracta Appliance con método turnOn() y turnOff().
        //  Implementa TV y WashingMachine con mensajes diferentes al encender y apagar.
        var maquina = new ArrayList<Appliance>();

        maquina.add(new TV());
        maquina.add(new WashingMachine());

        maquina.forEach(maquinas -> maquinas.turnOn());
        maquina.forEach(maquinas -> maquinas.turnOff());

    }

    public abstract static class Appliance {
        public abstract void turnOn();

        public abstract void turnOff();
    }

    public static class TV extends Appliance {

        @Override
        public void turnOn() {
            System.out.println("TV prendida. ");
        }

        @Override
        public void turnOff() {
            System.out.println("TV apagada ");
        }
    }

    public static class WashingMachine extends Appliance {

        @Override
        public void turnOn() {
            System.out.println("Washing machine prendida. ");
        }

        @Override
        public void turnOff() {
            System.out.println("Washing machine apagada ");
        }
    }

}
