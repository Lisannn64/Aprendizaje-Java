package Polymorphism;

import java.net.PortUnreachableException;
import java.util.ArrayList;

public class ClaseProducto {
    public static void main(String[] args) {

        // 9. Crea una clase Product con el método getPrice().
        //  Luego, Book y Electronic deben sobrescribirlo con su propia lógica de descuento.
        //  Recorre una lista de Product e imprime el precio final de cada uno.
        ArrayList<Producto> productos = new ArrayList<>();
        productos.add(new Book(1000, 20));
        productos.add(new Electronica(10000, 0));

        productos.forEach(producto -> {
            System.out.println(producto.getPrecio());
        });
    }

    public static class Producto {
        private int precio;

        public int getPrecio() {

            return precio;
        }

        public void setPrecio(int precio) {

            this.precio = precio;
        }
    }

    public static class Book extends Producto {
        private int descuento;

        public int getDescuento() {
            return descuento;
        }

        public void setDescuento(int descuento) {
            this.descuento = descuento;
        }

        public Book(int precio, int descuento) {
            this.setPrecio(precio);
            this.setDescuento(descuento);
        }

        @Override
        public int getPrecio() {
            return super.getPrecio() - (super.getPrecio() * getDescuento() / 100);
        }
    }

    public static class Electronica extends Producto {
        private int descuento;

        public int getDescuento() {
            return descuento;
        }

        public void setDescuento(int descuento) {
            this.descuento = descuento;
        }

        public Electronica(int precio, int descuento) {
            this.setPrecio(precio);
            this.setDescuento(descuento);
        }

        @Override
        public int getPrecio() {
            return super.getPrecio() - (super.getPrecio() * getDescuento() / 100);
        }
    }


}
