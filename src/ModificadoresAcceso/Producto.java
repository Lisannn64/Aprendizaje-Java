package ModificadoresAcceso;

public class Producto {

    //2- Crea una clase producto con el atributo privado precio. Añade el metodo setPrice que solo permita precios mayores a 0

    private int precio;

    public Producto(int precio){

        this.setPrecio(precio);

    }

    public void setPrecio(int precio){

        if (precio < 0){
            System.out.println("Error, precio negativo ");
        } else {
            this.precio = precio;
        }
    }

    public int getPrecio(){

        return precio;

    }
}
