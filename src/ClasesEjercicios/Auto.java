package ClasesEjercicios;

public class Auto {

    //4. Crea una clase Auto con atriburos marca y modelo y un metodo mostrarDatos()

    String marca;
    String modelo;

    public Auto(String marca, String modelo){

        this.marca = marca;
        this.modelo = modelo;

    }

    public void mostrarDatos(){

        System.out.println("Marca: " + marca + "Modelo: " + modelo);

    }

}
