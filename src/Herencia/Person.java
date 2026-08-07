package Herencia;

public class Person {

    public static void main(String[] args) {

        //Define una clase Person con los atributos nombre y edad.
        // Luego crear una clase Estudiante que agregue el atributo puntaje y un metodo study()


        var person = new Persona();
        var estudiante = new Estudiante();
        person.identidad("Lisandro ", 26);

        System.out.println("El nombre de la persona es: " + person.nombre + " y su edad es: " + person.edad);


        estudiante.identidad("Lisandro ", 26);
        estudiante.study();



    }

    public static class Persona {

        String nombre;
        int edad;

        public void identidad(String nombre, int edad) {

            this.nombre = nombre;
            this.edad = edad;


        }

    }

    public static class Estudiante extends Persona{

        public void study(){
            //super.identidad(nombre, edad);
            System.out.println("El alumno " + nombre + "De edad " + edad + " Se encuentra estudiando. ");


        }



    }
}
