package ClasesEjercicios;

public class Worker {

    //8. Crear un worker que reciba nombre y salario y un metodo para mostrar su salario

    String mombre;
    int saldo;

    public Worker(String nombre, int saldo){
        this.saldo = saldo;
        this.mombre = nombre;
    }

    public void salario(){

        System.out.println("El worker es: " + mombre + " y el salario es de: " + saldo);


    }
}
