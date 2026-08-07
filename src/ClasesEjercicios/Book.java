package ClasesEjercicios;

public class Book {
    //1. Crear una clase Book con atributos titulo y autor. Crea un objeto y muestra sus datos

    String titulo;
    String autor;

    public Book(String titulo, String autor) {

        this.titulo = titulo;
        this.autor = autor;

    }
    public void dicto(){

        System.out.println("El titulo es: " + titulo + " El autor es: " + autor);
    }

}
