package Herencia;

public class Pajaro {
    public static void main(String[] args) {

        //6- Crea una clase Bird con el metodo fly(). Luego crea Eagle que sobreescriba fly() pero también llame al método
        //original con super.fly()

        var aguila = new Eagle();
        aguila.fly();
    }

    public static class Bird{
        public void fly(){
            System.out.println("El pájaro está volando ");
        }
    }

    public static class Eagle extends Bird{
        @Override
        public void fly(){

            super.fly();
            System.out.println("El águila está volando");
        }
    }
}
