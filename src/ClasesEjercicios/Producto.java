package ClasesEjercicios;

public class Producto {

    //10. Crear una clase Product y un metodo que aplique un descuento sobre su precio.

    int precio;
    int descuento;

    public Producto(int precio, int descuento){
        this.precio = precio;
        this.descuento = descuento;

    }

    public int tomarDescuento(){

        return precio - (precio*descuento)/100;

    }
}
