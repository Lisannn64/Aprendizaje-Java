package Abstracción;

import Polymorphism.ClaseCharacter;

import java.util.ArrayList;

public class InterfazJuego {
    public static void main(String[] args) {

        // 2. Crea una interfaz Playable con el método play().
        //  Luego implementa esa interfaz en dos clases: Guitar y Piano.
        //  Cada una debe mostrar un mensaje diferente al ejecutarse.
        ArrayList<Playable> instrumento = new ArrayList<>();
        instrumento.add(new Guitar());
        instrumento.add(new Piano());

        instrumento.forEach(instrumentoATocar ->
                instrumentoATocar.play());
    }
    interface Playable{
        void play();
    }
    public static class Guitar implements Playable {
        @Override
        public void play() {
            System.out.println("Tocando la guitarra ");
        }
    }
    public static class Piano implements Playable {
        @Override
        public void play() {
            System.out.println("Tocando el piano ");
        }
    }
}
