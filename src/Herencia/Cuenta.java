package Herencia;

public class Cuenta {
    public static void main(String[] args) {

        // 8. Account tiene un saldo y métodos para deposit() y withdraw(). SavingsAccount hereda y agrega un método addInterest().
        var cuenta = new Account.GuardarCuenta(200);

        System.out.println(cuenta.getSaldo());
        cuenta.agregarIntereses(10);
        System.out.println(cuenta.getSaldo());
    }

    public static class Account {

        private int saldo;

        public Account(int saldo) {
            this.saldo = saldo;
        }

        public int deposit(int cantidad) {
            if (cantidad > 0) {
                this.saldo += cantidad;
            }
            return saldo;
        }

        public int retirar(int cantidad) {
            if (cantidad > 0 && cantidad <= saldo) {

                return saldo -= cantidad;

            }
            return saldo;
        }

        public int getSaldo() {
            return saldo;
        }

        public static class GuardarCuenta extends Account {


            public GuardarCuenta(int saldo) {
                super(saldo);
            }

            public int agregarIntereses(int porcentaje) {

                deposit(getSaldo() * porcentaje / 100);
                return getSaldo();
            }
        }
    }
}
