package Estructuras;

public class While {
    public static void main(String[] args) {


        //recorrer con condicionales...

        int indice = 0;
        while(indice < 5){
            System.out.println("Contador ");
            indice++; //MUY IMPORTANTE EL ++ para no generar un bucle infinito

        }

        Integer[] numeros = {1, 5, 2, 4 ,2 ,3};

        indice = 0;
        boolean encontrado = false;

        while(!encontrado && indice < 5){
            System.out.println("Buscando Contador ");

            indice++;

            if (indice == 3){
                encontrado = true;
            }
        }


        //do while (bucle que se ejecuta simepre una vez, hasta cierto punto)

        indice = 0;

        do{
            System.out.println("explorando bucles");
            indice++;
        } while(indice < 0);
        //se ejecuta al menos una vez ya sea falsa la entrada al while


        //ROMPER EL BUCLE (BREAK)


        //creo un array de nombbres:
        String[] nombres = {"Ruben", "Luciana", "Renata"};

        for (String nombre : nombres){

            System.out.println(nombre);
            if (nombre.equals("Luciana")) {
                break;
            }
            System.out.println(nombre);


        }
        //Para seguir de largo un elemento en el recorido sin dejar de imprimirlo o cortarlo, se usa continue

        for (String nombre : nombres){
            if (nombre.equals("Luciana")){
                continue;

            }
            System.out.println(nombre);
        }



    }
}
