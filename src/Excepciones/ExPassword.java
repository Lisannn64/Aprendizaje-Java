package Excepciones;

public class ExPassword {
    public static void main(String[] args) {

        // 9. Crea una función checkPassword(String pass) que lance una excepción si la contraseña es demasiado corta.

        try {
            var contraseña = new Contraseña("asdds");
            contraseña.checkPassword();
        } catch (PasswordException e){
            System.out.println(e.getMessage());
        }
    }

    public static class Contraseña {
        private String password;

        public Contraseña(String password) {
            this.password = password;
        }
        public void checkPassword() throws PasswordException {
            if (password.length() < 6) {
                throw new PasswordException("Error, la contraseña es muy corta. ");
            }else {
                System.out.println("Contraseña creada con éxito. ");
            }
        }
    }



    public static class PasswordException extends Exception {
        public PasswordException(String message) {
            super(message);
        }
    }
}
