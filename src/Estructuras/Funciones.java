package Estructuras;

import java.util.ArrayList;
import java.util.Arrays;

public class Funciones {
    public static void main(String[] args) {

        for (int i = 0; i < 4; i++){

            var usuarios = new ArrayList<>(Arrays.asList("Lisandro", "Luciana", "Renata"));

            enviarMail();
            enviarMensaje("Lisandro", 1173600760);
            nuevoMail(usuarios);
        }


        //Crear una funcion que no retorne nada (SOLO UN STATIC ACEPTA OTRO STATIC)
    }




    //FUNCIONES CON PARAMETROS: (puede incluir varios valores incluso arrayList)

    public static void enviarMensaje(String persona, Integer numero){
        System.out.println("Mensaje enviado a: " + persona + numero);
    }

    public static void nuevoMail(ArrayList<String> enviarMail){
        System.out.println("Nuevo mail enviado a: "  + enviarMail);
    }



    //FUNCIONES CON RETORNO


    public static void enviarMail() {
        System.out.println("Enviando mail...");

    }



    public static boolean enviarMailWhithState(){
        System.out.println("Enviando mail...");
        return true;
    }


}

