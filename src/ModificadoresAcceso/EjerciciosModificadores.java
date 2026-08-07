package ModificadoresAcceso;

public class EjerciciosModificadores {

    public static void main(String[] args) {

        //1- Crear una clase Person con los atributos privados name y age y utilizarl los metodos getName(), setAge(), setAge()
        // para asignar los valores y mostrarlos desde otra clase.
        //

        var persona = new Persona("Lisandro ", 26);

        System.out.println(persona.getNombre() + " " + persona.getEdad());


        //2- Crea una clase producto con el atributo privado precio. Añade el metodo setPrice que solo permita precios mayores a 0

        var producto = new Producto(123);

        System.out.println("El precio es de $" + producto.getPrecio());


        //3- Crea una clase cuentaBancaria con el atributo privado balance. Implementa los metodos de deposito y de retiro
        // de fondos que valide las cantidades correctamente

        var cuentabancaria = new CuentaBancaria(10000);


        System.out.println("El balance actual es de $" + cuentabancaria.getBalance());
        System.out.println("Se decide depositar dinero y ahora el balance actual es de $" + cuentabancaria.depositar(-4000));
        System.out.println("Se decide retirar dinero y ahora el balance actual es de $" + cuentabancaria.retirar(-44000));


        //4- Crear una clase libro con el atributo privado titulo que nos permite leerlo, pero no modificarlo

        var libro = new Libro("ostia");

        System.out.println("Estás por leer el siguiente título: " + libro.getTitulo());


        //6- Crea una clase User con los atributos privados username y contraseña. Implementar los metodos setUsetname(), setContraseña
        //y el checkContraseña() que compare contraseñas

        var user = new User("Lisannn64", "4239");

        System.out.println("El usuario es: " + user.getUsername() + " y la contraseña es: " + user.checkPassword("4239"));


        //7-Crea una clase Empleado con el atributo privado salario. Agregar el metodo aumentarSalario que permita aumentos positivos


        var empleado = new Empleado(1000000);
        empleado.aumentarSalario(20);

        System.out.println("El sueldo base es de $" + empleado.getSalario());


        //8- Crear una clase Rectangulo con los atributos privados base y altura. Agregar setters y el metodo calcularArea()

        var rectangulo = new Rectangulo(8, 4);

        System.out.println(rectangulo.calcularArea() + " Area. " + rectangulo.calcularPerimetro() + " perimetro.");


        //9- Crea una clase estudiante con el atributo privado puntaje. Agregar metodos setpuntaje y aprobado que retorne true si la nota es

        var estudiante = new Estudiante(60);

        System.out.println("Nota: " + estudiante.getPuntaje() + " ¿Aprobado? " + estudiante.nota());


        //10- Crear una clase auto con el atributo privado velocidad. Agregar los metodos acelerar que aumente la velocidad
        //(maximo 120) y frenar que reduzca la velocidad (minimo 0)

        var auto = new Auto(100);

        System.out.println("Velocidad actual " + auto.getVelocidad());
        System.out.println("Acelerando... ahora estás en " + auto.acelerar(21));
        System.out.println("Frenando...." + auto.frenar(20));
    }
}
