package Herencia;

public class Trabajador {

    public static void main(String[] args) {

        //4- La case Employee tiene los atributos name y salary. Manager hereda de Employee y agreaga el atributo deparment

        var jefe = new Manager("Lisandro", 250000, "Planta");

        jefe.departamento();
            }

    public static class Empleado {


        public Empleado(String nombre, int salario) {
            this.nombre = nombre;
            this.salario = salario;
        }
        private String nombre;
        private int salario;

        public void nuevoEmpleado(String nombre, int salario) {
            this.nombre = nombre;
            this.salario = salario;
        }

        public String getNombre() {
            return nombre;
        }

        public int getSalario() {
            return salario;
        }

        public void setNombre(String nombre) {
            this.nombre = nombre;
        }
        public void setSalario(int salario) {
            this.salario = salario;
        }
    }

    public static class Manager extends Empleado{

        private String puesto;

        public Manager(String nombre, int salario, String puesto) {

            super(nombre, salario);
            this.puesto = puesto;
        }
        public void departamento(){
            System.out.println(getNombre());
            System.out.println(getSalario());
            System.out.println(puesto);

        }


    }
}
