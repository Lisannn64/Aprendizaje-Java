package Excepciones;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;

public class ExceptArray {
    public static  void main(String[] args) {

        // 2. Crea un array de 3 elementos e intenta acceder al índice 5. Captura el ArrayIndexOutOfBoundsException.

        int[] numeros = {64, 24, 26};

        try {
            System.out.println(numeros[5]);
        }catch (ArrayIndexOutOfBoundsException e){
            System.out.println("Error, indice inexistente ");
        }

    }
}
