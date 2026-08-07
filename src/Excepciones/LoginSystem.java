package Excepciones;

import javax.security.auth.login.LoginException;

public class LoginSystem {
    public static void main(String[] args) {

        // 10. Implementa una clase LoginSystem que use una excepción personalizada LoginFailedException si el usuario o contraseña son incorrectos.


        try {
            var usuarioNuevo = new Login("Lisandro", "12345");
            usuarioNuevo.checkUser("Lisandro", "12345");
            System.out.println("Ingreso exitoso. ");
        } catch (LoginFailedException e) {
            System.out.println(e.getMessage());
        } finally {
            System.out.println("Fin de proceso de inicio de sesión. ");
        }

    }

    public static class Login {

        private String contraseña;
        private String usuario;

        public Login(String usuario, String contraseña) {
            this.usuario = usuario;
            this.contraseña = contraseña;
        }

        public void checkUser(String usuario, String contraseña) throws LoginFailedException {
            if (!contraseña.equals(this.contraseña) || !usuario.equals(this.usuario)) {
                throw new LoginFailedException("Error, contraseña o usuario incorrectas. ");
            }
        }


    }

    public static class LoginFailedException extends Exception {
        public LoginFailedException(String msg) {
            super(msg);
        }
    }
}

