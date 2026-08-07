package ModificadoresAcceso;

public class Libro {

    //4- Crear una clase libro con el atributo privado titulo que nos permite leerlo, pero no modificarlo

    private String titulo;

    public Libro(String titulo){
        this.titulo = titulo;
    }



    public String getTitulo(){

        return titulo;

    }
}
