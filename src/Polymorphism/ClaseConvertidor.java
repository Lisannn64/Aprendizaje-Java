package Polymorphism;

public class ClaseConvertidor {
    public static void main(String[] args) {

        // 8. Crea una clase Converter con métodos convert(int), convert(double), y convert(String) que devuelvan diferentes formatos de texto.
        Converter convertidor = new Converter();
        convertidor.convert(14);
        convertidor.convert(15.4);
        convertidor.convert("Frase de prueba");


    }
    public static class Converter {
        public void convert(int numero){
            System.out.println("Convirtiendo numero: " + numero);
        }
        public void convert(double decimal) {
            System.out.println("Convirtiendo decimal: " + decimal);
        }
        public void convert(String palabra) {
            System.out.println("Convirtiendo palabra: " + palabra);
        }
    }
}
