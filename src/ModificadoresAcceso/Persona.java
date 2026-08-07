package ModificadoresAcceso;

public class Persona {

    //1- Crear una clase Person con los atributos privados name y age y utilizarl los metodos getName(), setAge(), setAge() para asignar los valores
    //y mostrarlos desde otra clase.

    private String nombre;
    private int edad;

    public Persona (String nombre, int edad){

        this.setEdad(edad);
        this.setNombre(nombre);
    }
    public int getEdad(){
        return edad;
    }
    public String getNombre(){
        return nombre;
    }

    public void setEdad(int edad){
        if (edad < 0 || edad > 120){
            System.out.println("Error, edad invalida ");
        } else {
            this.edad = edad;
        }
    }

    public void setNombre(String nombre){

        this.nombre = nombre;

    }
}
