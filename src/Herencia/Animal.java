package Herencia;

public class Animal {

    public static void main(String[] args) {

        //3- Crea una clase Animal con el metodo hacerSonido(). Hacer que Perro diga "woof" y Gato diga "Miau" sobreescribiendo ese metodo
        var animales = new Animales();
        var perro = new Perro();
        var gato = new Gato();
        animales.hacerSonido();
        perro.hacerSonido();
        gato.hacerSonido();

    }

    public static class Animales {

        public void hacerSonido() {

            System.out.println("El animal hace un sonido ");
        }
    }

    public static class Perro extends Animales {

        public void hacerSonido() {

            System.out.println("El perro hace Woof ");
        }
    }

    public static class Gato extends Animales {
        public void hacerSonido() {
            System.out.println("El gato hace Miau ");
        }
    }
}
