package Abstracción;

import java.util.ArrayList;

public class InterfazPayable {
    public static void main(String[] args) {

        // 10. Crea una interfaz Payable con el método pay().
        //  Luego implementa las clases Invoice y EmployeePayment, cada una mostrando un mensaje de pago diferente.
        ArrayList<Payable> pagos = new ArrayList<>();

        pagos.add(new EmployeePayment());
        pagos.add(new Invoice());

        pagos.forEach(recibos -> recibos.pay());

    }
    interface Payable {
        void pay();
    }

    public static class Invoice implements Payable {
        @Override
        public void pay() {
            System.out.println("Factura a pagar ");
        }

    }
    public static class EmployeePayment implements Payable {
        @Override
        public void pay() {
            System.out.println("Recibo de sueldo al día de la fecha ");
        }
    }
}
