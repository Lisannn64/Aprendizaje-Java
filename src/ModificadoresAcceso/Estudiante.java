package ModificadoresAcceso;

public class Estudiante {

    //9- Crea una clase estudiante con el atributo privado puntaje. Agregar metodos setpuntaje y aprobado que retorne true si la nota es

    private int puntaje;

    public void setPuntaje(int puntaje) {
        this.puntaje = puntaje;
    }

    public  boolean nota(){


            return puntaje >= 60 && puntaje <= 100;

    }

    public Estudiante(int puntaje){
        this.puntaje = puntaje;
    }

    public int getPuntaje(){
        return puntaje;
    }
}
