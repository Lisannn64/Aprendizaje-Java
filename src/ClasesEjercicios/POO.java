package ClasesEjercicios;

import java.util.ArrayList;

public class POO  {

    public static void main(String[] args) {

        //1. Crear una clase Book con atributos titulo y autor. Crea un objeto y muestra sus datos

        var book = new Book("Programación 2 ", "Lisandro  ");

        book.dicto();


        //2. Crear una clase Perro con un metodo ladrar() que imprima su sonido

        Perro perro = new Perro();

        perro.bark();


        //3. añade un constructori a la clase book que reciba titulo y autor (ya completado en el 1)

        //4. Crea una clase Auto con atriburos marca y modelo y un metodo mostrarDatos()

        var auto = new Auto(" Toyota. ", " 2026 ");

        auto.mostrarDatos();


        //5. Crear una clase estudiante con atributo puntaje y un metodo que diga si aprobo (mayor o igual a 60)

        var puntaje = new Estudiante(60);

        puntaje.getPuntaje();



        //6. Crear una clase cuentaBancaria con atributo balance y un metodo depositar() que sume el saldo


        var cuentabancaria = new CuentaBancaria(10);

        cuentabancaria.depositar(500);
        cuentabancaria.depositar(520);



        //7. crear una clase rectangulo con métodos para calcular el area y el perímetro

        var rectangulo = new Rectangulo(3, 6);

        System.out.println("El area del rectangulo es: " + rectangulo.area());
        System.out.println("El perimetro del rectangulo es: " + rectangulo.perimetro());



        //8. Crear un worker que reciba nombre y salario y un metodo para mostrar su salario

        var worker = new Worker("Lisandro ", 1000000);

        worker.salario();


        //9. Crea varios objetos Person y guardarlos en un Arraylist

        ArrayList<Persona> personas = new ArrayList<>();

        personas.add(new Persona("Lisandro "));
        personas.add(new Persona("Luciana "));

        //10. Crear una clase Product y un metodo que aplique un descuento sobre su precio.

        var producto = new Producto(2000, 25);

        System.out.println("El valor del producto es: " + producto.tomarDescuento() + " Su precio original fue de $" + producto.precio
        + " y su descuento fue de " + producto.descuento + "%.");
    }











}

