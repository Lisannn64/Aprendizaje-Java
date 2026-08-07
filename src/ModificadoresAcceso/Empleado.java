package ModificadoresAcceso;

public class Empleado {

    //7-Crea una clase Empleado con el atributo privado salario. Agregar el metodo aumentarSalario que permita aumentos positivos


    private int salario;
    int aumento;


    public int getSalario(){
        return salario;
    }

    public void aumentarSalario(int porcentaje) {

        if (porcentaje <= 0) {
            System.out.println("El aumento debe ser positivo.");
            return;
        }

        salario += (salario * porcentaje) / 100;
    }

    public int getAumento(){
        return aumento;
    }

    public Empleado(int salario){

        this.salario = salario;


    }


}
