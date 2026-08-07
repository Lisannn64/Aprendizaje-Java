package ModificadoresAcceso;

public class User {

    //6- Crea una clase User con los atributos privados username y contraseña. Implementar los metodos setUsetname(), setContraseña
    //y el checkContraseña() que compare contraseñas

    private String username;
    private String contraseña;

    public User (String username, String contraseña){

        this.username = username;
        this.contraseña = contraseña;

    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }



    public void setContraseña(String contraseña){
        this.contraseña = contraseña;
    }

    public boolean checkPassword(String contraseña) {

        return contraseña.equals(this.contraseña);


    }




}
