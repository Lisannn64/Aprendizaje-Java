package Abstracción;

public class AbstractaEmployee {
    public static void main(String[] args) {

        // 5. Crea una clase abstracta Employee con un método calculateSalary().
        //  Implementa FullTimeEmployee y PartTimeEmployee con lógica diferente para calcular el salario.
        FulltimeEmployee empleado = new FulltimeEmployee(6000);
        System.out.println(empleado.calcularSalario());

        ParttimeEmployee empleado2 = new ParttimeEmployee(6000);
        System.out.println(empleado2.calcularSalario());


    }

    public abstract static class Employee {
        public abstract double calcularSalario();
    }

    public static class FulltimeEmployee extends Employee {
        private int cobroHora;
        private int horas = 8;

        public FulltimeEmployee(int cobroHora) {
            this.cobroHora = cobroHora;
        }

        @Override
        public double calcularSalario() {
            return horas * cobroHora;
        }


    }

    public static class ParttimeEmployee extends Employee {
        private int cobroHora;
        private int horas = 4;

        public ParttimeEmployee(int cobroHora) {
            this.cobroHora = cobroHora;
        }

        @Override
        public double calcularSalario() {
            return horas * cobroHora;
        }
    }
}

