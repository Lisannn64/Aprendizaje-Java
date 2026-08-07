package Herencia;

public class Dispositivo {
    public static void main(String[] args) {

        // 7. Haz una clase Device con un constructor que imprima “Device created”.
        // Luego crea Phone que herede de Device y en su constructor imprima “Phone ready”.

        var dispositivo = new Phone();

    }

    public static class Device{
        public Device(){
            System.out.println("Dispositivo creado. ");
        }
    }

    public static class Phone extends Device{
        public Phone(){
            super();
            System.out.println("Dispositivo listo. ");
        }
    }

}
