package ClasesEjercicios;

public class CuentaBancaria {

    //6. Crear una clase cuentaBancaria con atributo balance y un metodo depositar() que sume el saldo

    int balance;
    int saldo = 0;


    public CuentaBancaria(int balance) {
        this.balance = balance;
    }

    public int depositar(int saldo) {
        balance += saldo;
        System.out.println("Su saldo actual es de: " + balance);
        return balance;
    }

}
