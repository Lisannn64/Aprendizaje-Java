package Excepciones;

public class ExTemperatura {

    public static void main(String[] args) {

        TemperatureChecker prueba = new TemperatureChecker(51);

        try {
            prueba.calcularTemperatura();
            System.out.println("Temperatura correcta.");
        } catch (TemperaturaException e) {
            System.out.println(e.getMessage());
        }

        System.out.println("El programa continúa.");
    }

    public static class TemperatureChecker {

        private int grados;

        public TemperatureChecker(int grados) {
            this.grados = grados;
        }

        public void calcularTemperatura() throws TemperaturaException {

            if (grados < -50 || grados > 50) {
                throw new TemperaturaException("Error: temperatura fuera del rango permitido.");
            }

        }
    }

    public static class TemperaturaException extends Exception {

        public TemperaturaException(String mensaje) {
            super(mensaje);
        }

    }

}