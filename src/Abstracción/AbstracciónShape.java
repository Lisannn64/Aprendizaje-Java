package Abstracción;

public class AbstracciónShape {
    public static void main(String[] args) {

        // 1. Crea una clase abstracta Shape con el método calculateArea().
        //  Luego implementa dos subclases: Circle y Rectangle, y haz que cada una calcule su propia área.


        Rectangle rectangulo = new Rectangle(14, 6);
        System.out.println("Area del rectangulo: " + rectangulo.calcularArea());

        Circle circle = new Circle(5);
        System.out.println("Area del circulo: " + circle.calcularArea());

    }

    public abstract static class Shape {
        public abstract double calcularArea();
    }

    public static class Rectangle extends Shape {
        private int base;
        private int altura;

        public Rectangle(int base, int altura) {
            this.base = base;
            this.altura = altura;
        }
        @Override
        public double calcularArea() {

            return base * altura;
        }

    }
    public static class Circle extends Shape {
        private int radio;
        public Circle(int radio) {
            this.radio = radio;
        }
        @Override
        public double calcularArea() {
            return (Math.PI * radio * radio);
        }
    }
}
