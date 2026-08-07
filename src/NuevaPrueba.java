public class NuevaPrueba {
    static void main(String[] args) {
        System.out.println("Lisandro "+ "asd");
        //esto es un commentary
        //esto es otro comentario
        System.out.println("26 "+ "Rojo "+ "Florencio Varela ");
        System.err.println("Error, usted no puede hacer eso ♪♥😀 ");

        String nombre = "Lisandro Nuñez";
        System.out.println(nombre);

        int edad = 26;
        System.out.println(edad);

        double altura = 1.72;
        System.out.println(altura);

        boolean mentiroso = true;
        mentiroso = false;
        System.out.println(mentiroso);

        final String mail = "lisan.rnunez@gmail.com";
        System.out.println(mail);

        char inicial = 'L';
        System.out.println(inicial);

        String direccion = "Ruy Diaz de Guzman 1228";
        System.out.println(direccion);
        direccion = "R.R de guzman 1174";


        System.out.println(direccion);

        int A = 20;
        int B = 64;
        System.out.println(A+B);

        String animal;

        animal = "Camaleón";
        System.out.println(animal);

        //operadores

        var a = 5;
        var b = 10;
        System.out.println("suma " + (a+b) + "\n" + "resta " +(a-b) +
        "\n" + "división " + (a/b) + "\n" + "multiplicación " + (a*b));

        System.out.println(!(a > b) && (a != b));
        System.out.println((a == b) || (b > a));
        System.out.println((a <= b) || (b == a));


        System.out.println((a - b) != (a * b));
        System.out.println((++a + b) == (a++ + b));
        System.out.println((a-- < b) || (b++ > --a));

        //cadenas de texto, manejo de strings

        //1. concatenar dos cadenas de texto.

        String texto1 = "buenas a todos ";
        String texto2 = "los campos";
        String nombres = "Lisandro";

        System.out.println(texto1 + texto2);

        //mostrar la longitud de una cadena de texto
        System.out.println(texto1.length());

        //mostrar el primer y último caracter de un string

        System.out.println(texto1.charAt(0));
        System.out.println(texto1.charAt(13));

        //convertir en mayus y minus un texto

        System.out.println(texto1.toUpperCase());
        System.out.println(texto1.toLowerCase());

        //comprueba si una cadena de texto contiene una palabra concreta

        System.out.println(texto1.contains(texto2));
        System.out.println(texto2.contains("cam"));

        //formatear un string con un entero

        System.out.println(String.format("Hola,%s de edad %d ", nombres, edad));

        //sustituír los espacios en blanco al principio y al final de un string

        System.out.println(texto1.trim());

        //sustituír los espacios en blanco por un "-"

        System.out.println(texto1.replace(" ", "-"));

        //comprobar si dos strings tienen la misma longitud

        System.out.println(texto1.equals(texto2));
        System.out.println(texto1.length() == texto2.length());

        //condicionales

        //Establecer la edad de un usuario y mostrar si puede votar (mayor o igual a 18)

        int voto = 18;

        if (voto < 18){
            System.out.println("No tiene la edad suficiente para votar ");

        } else {
            System.out.println("Puede votar. ");
        }


        //declarar dos numeros y mostrar cuál es mayor o si son iguales

        int numero1 = 19;
        int numero2 = 19;

        if (numero1 > numero2){
            System.out.println("El numero 1 es mayor que el numero 2");
        } else if (numero1 == numero2) {
            System.out.println("Los numeros son iguales. ");
        }else {
            System.out.println("El numero 2 es mayor que el numero 1 ");
        }


        //dado un numero, verificar si es positivo, negativo o cero

        var numero = 10;
        if(numero > 0){
            System.out.println("El numero es positivo ");
        } else if (numero == 0) {
            System.out.println("El numero es un 0 (cero) ");
        }else {
            System.out.println("El numero es negativo. ");
        }


        //Crear un programa que diga si un numero es par o impar

        if (numero%2 == 0){
            System.out.println("El numero es un numero par. ");
        }else {
            System.out.println("El numero es un numero impar");
        }


        //Verificar si un numero está en el rango del 1 al 100

        numero = 14;
        if (numero > 0 && numero <=100){
            System.out.println("El numero está en el rango del 1 al 100");
        }else {
            System.out.println("El numero no está en el rango preestablecido.");
        }


        //Deckarar una variable con el día de la semana(1-7) y mostar el nombre con switch

        int dia = 8;
        switch (dia) {
            case 1:
                System.out.println("Lunes");
                break;


            case 2:
                System.out.println("Martes");
                break;

            case 3:
                System.out.println("Miercoles");
                break;

            case 4:
                System.out.println("Jueves");
                break;

            case 5:
                System.out.println("Viernes");
                break;

            case 6:
                System.out.println("Sabado");
                break;

            case 7:
                System.out.println("Domingo");
                break;
            default:
                System.out.println("Carácter invalido");
        }



    //  simular un sistema de notas, de aprobado, regular o desaprobado (0-100)

        var nota = 101;
        if(nota < 0 || nota > 100){
            System.out.println("Error, valor incorrecto");
        }else if(nota > 70){
            System.out.println("Está aprobado. ");
        }else if(nota > 30){
            System.out.println("Está regular ");
        }else{
            System.out.println("Está desaprobado. ");
        }



        // Escribir un programa que determine si puede entrar al cine: debe tener al menos 15 años o ir acompañado.

        boolean acompañado = false;
        edad = 15;

        if (edad >= 15 || acompañado == true){
            System.out.println("Puede entrar al cine ");
        }else {
            System.out.println("No puede entrar al cine ");
        }
    }


}
