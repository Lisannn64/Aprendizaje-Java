package Herencia;

public class Forma {
    public static void main(String[] args) {


        //-5 Crea una clase abstracta Shape con un métoddo calcularArea(). Luego implementa ese método en Circle y Rectangle.

        Shape circulo = new Circle(5);
        var rectangulo = new Rectangle(5,7);
        System.out.println(circulo.calcularArea());
        System.out.println(rectangulo.calcularArea());
    }


    public abstract static class Shape{
        public abstract double calcularArea();
    }

    public  static class Rectangle extends Shape {

        private int base;
        private int altura;

        public  Rectangle(int base, int altura) {
            this.base = base;
            this.altura = altura;
        }

        @Override
        public double calcularArea(){
            return base*altura;
        }

    }

    public  static class Circle extends Shape {
        private int radio;

        public Circle(int radio) {
            this.radio = radio;
        }
        @Override
        public double calcularArea(){
            return Math.PI*radio*radio;
        }

    }

}

