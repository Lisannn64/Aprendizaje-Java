package Polymorphism;

import java.util.ArrayList;

public class ClaseCharacter {
    public static void main(String[] args) {

        // 10. Crea una clase Character con método attack().
        //  Luego crea subclases Warrior, Archer, Mage con ataques diferentes.
        //  En main, crea un array de Character y llama a attack() para cada uno.
        ArrayList<Character> personaje = new ArrayList<>();
        personaje.add(new Mage());
        personaje.add(new Archer());
        personaje.add(new Warrior());

        personaje.forEach(personajes ->
                personajes.attack());

    }
    public static class Character {
        public void attack(){
            System.out.println("Está atacando ");
        }
    }
    public static class Warrior extends Character{
        @Override
        public void attack(){
            System.out.println("El guerrero ataca con la espada ");
        }
    }
    public static class Archer extends Character{
        @Override
        public void attack(){
            System.out.println("El arquero dispara una flecha ");
        }
    }
    public static class Mage extends Character{
        @Override
        public void attack(){
            System.out.println("El mago tira un hechizo ");
        }
    }
}
