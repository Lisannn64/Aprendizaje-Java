package ModificadoresAcceso;

public class Auto {

    //10- Crear una clase auto con el atributo privado velocidad. Agregar los metodos acelerar que aumente la velocidad
    //(maximo 120) y frenar que reduzca la velocidad (minimo 0)

    private int velocidad;


    public Auto(int velocidad){
        this.setVelocidad(velocidad);
    }

    public void setVelocidad(int velocidad){

        this.velocidad = velocidad;

    }

    public int getVelocidad(){

        return velocidad;

    }

    int nuevaVelocidad;

    public int acelerar(int nuevaVelocidad){


        if (velocidad + nuevaVelocidad <= 0 || velocidad + nuevaVelocidad > 120) {
            System.out.println("Velocidad invalida");
            return velocidad;
        } else {
            this.velocidad += nuevaVelocidad;
        }
        return velocidad;

    }

    public int frenar(int nuevaVelocidad){

        if (velocidad - nuevaVelocidad < 0 || velocidad - nuevaVelocidad > velocidad) {

            System.out.println("Velocidad invalida");
            return velocidad;
        } else{
            this.velocidad -= nuevaVelocidad;
        }
        return velocidad;

    }




}
