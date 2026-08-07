package ModificadoresAcceso;

public class Rectangulo {

    //8- Crear una clase Rectangulo con los atributos privados base y altura. Agregar setters y el metodo calcularArea()


    private int base;
    private int altura;
    int perimetro;
    int area;



    public void setBase(int base){
        this.base = base;
    }

    public void setAltura(int altura){
        this.altura = altura;
    }

    public int calcularPerimetro(){

        return   (2*base + 2*altura);

    }

    public int calcularArea(){

        return   base*altura;

    }

    public int getArea(){
        return area;
    }
    public int getPerimetro(){
        return perimetro;
    }


    public Rectangulo(int base, int altura){
        this.setAltura(altura);
        this.setBase(base);
    }


}