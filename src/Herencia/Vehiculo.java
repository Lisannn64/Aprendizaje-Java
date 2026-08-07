package Herencia;

import org.w3c.dom.ls.LSOutput;

public class Vehiculo {

    public static void main(String[] args) {

        //1- Crear una clase vehiculo con metodo mover. Luego crear una subclase Auto que herede de vehiculo y agrega el
        //metodo bocina

        var vehiculo = new Vehiculos();
        var auto = new Auto();

        vehiculo.mover();
        auto.mover();
        auto.bocina();


    }

    public static class Vehiculos{

        public void mover(){

            System.out.println("El vehiculo se está moviendo ");

        }

    }
    public static class Auto extends Vehiculos{

        public void bocina(){

            System.out.println("Toca la bocina ");
        }

        @Override
        public void mover(){

            System.out.println("El auto se está moviendo ");

        }




    }

}