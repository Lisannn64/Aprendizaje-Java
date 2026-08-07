package Polymorphism;

import java.util.ArrayList;

public class ClasePrinter {
    public static void main(String[] args) {

        // 3. Crea una clase Printer con varios métodos print() sobrecargados que acepten diferentes tipos de parámetros (String, int, double).
        // Llama a cada uno desde main.

        Printer printer = new Printer();
        printer.print("Hola Mundo");
        printer.print(123);
        printer.print(13.5);


    }

    public static class Printer {

        public  void print(String texto){
            System.out.println("Imprimiendo texto... " + texto);
        }
        public void print(int numero){
            System.out.println("Imprimiendo numero... " + numero);
        }
        public void print(double decimal){
            System.out.println("Imprimiendo decimal... " + decimal);
        }



    }



}
