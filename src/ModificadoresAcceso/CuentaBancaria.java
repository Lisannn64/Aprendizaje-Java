package ModificadoresAcceso;

public class CuentaBancaria {

    //3- Crea una clase cuentaBancaria con el atributo privado balance. Implementa los metodos de deposito y de retiro
    // de fondos que valide las cantidades correctamente

    private int balance;


    public CuentaBancaria(int balance){

        this.balance = balance;

    }

    public int depositar(int cantidad){

        if (cantidad < 0) {
            System.out.println("El cantidad es negativo");
            return balance;
        }

        return balance+=cantidad;


    }
    public int retirar(int cantidad){

        if (cantidad > balance){
            System.out.println("Fondos insuficientes  ");
            return balance;
        }

        if (cantidad <= 0){
            System.out.println("La cantidad no puede ser negativa ");
            return balance;

        }


        return balance -= cantidad;

    }

    public int getBalance(){

        return balance;

    }


}
