package Extras;

import ModificadoresAcceso.User;

public class ExtraUser {

    static String user = "Usuario global: Lisandro ";

    public static void main(String[] args) {

        // 9. Define una clase User con una constante APP_NAME, una variable global username y una función que imprima ambas.

        Userr.leerNombres();
    }

    public static class Userr {

        public static final String APP_NAME = "Mi aplicacion ";

        public static void leerNombres() {
            System.out.println("App: " + APP_NAME);
            System.out.println("Nombre: " + user);
        }
    }

}
