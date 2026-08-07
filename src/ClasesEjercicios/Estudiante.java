package ClasesEjercicios;

public class Estudiante {

    //5. Crear una clase estudiante con atributo puntaje y un metodo que diga si aprobo (mayor o igual a 60)

    int puntaje;

    public Estudiante(int puntaje){
        this.puntaje = puntaje;
    }

    public void getPuntaje(){

        if (puntaje <0 || puntaje > 100){
            System.out.println("Puntaje invalido");
        }else if (puntaje <= 60){
            System.out.println("Está desaprobado ");
        } else {
            System.out.println("Está aprobado! ");
        }
    }
}
