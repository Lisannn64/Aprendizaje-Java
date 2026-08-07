package Polymorphism;

import java.util.ArrayList;

public class ClaseShape {
    public static void main(String[] args) {

        // 2. Crea una clase Shape con el método calculateArea().
        //  Luego implementa subclases Circle y Rectangle con sus propias fórmulas.
        //  Usa una lista de Shape para recorrer e imprimir el área de varias figuras.

        ArrayList<Shape> formulas = new ArrayList<>();
        formulas.add(new Rectangle(5, 8));
        formulas.add(new Circle(4));

        for (Shape formula : formulas) {
            System.out.println(formula.calcularArea());
        }
    }

    public static class Shape {
        public double calcularArea() {
            return 0;
        }
    }

    public static class Circle extends Shape {
        private int radio;

        public double calcularArea() {
            System.out.println("Calculando area de circulo...");
            return (Math.PI * radio * radio);
        }

        public Circle(int radio) {
            this.radio = radio;
        }

    }

    public static class Rectangle extends Shape {
        private int base;
        private int altura;

        public double calcularArea() {
            System.out.println("Calculando area de rectangle...");
            return (base * altura);
        }

        public Rectangle(int base, int altura) {
            this.base = base;
            this.altura = altura;
        }
    }
}
