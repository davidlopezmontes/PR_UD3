package tema4.practica1;

public class App {

    static void main(String[] args) {
        Circulo miCirculo = new Circulo();
        System.out.println(miCirculo.area());
        System.out.println(miCirculo.diametro());
        System.out.println(miCirculo.circunferencia());
        System.out.println(miCirculo.toString());

        Rectangulo miRectangulo = new Rectangulo(2,4);
        System.out.println(miRectangulo.area());
        System.out.println(miRectangulo.perimetro());
        System.out.println(miRectangulo.diagonal());

        System.out.println("\n*** COCHES ***");
        Coche coche1 = new Coche("1234ABC");
        Coche coche2 = new Coche("5678DEF");

        coche1.acelerar(50);
        coche1.acelerar(20);
        coche1.frenar(10);
        coche2.acelerar(80);
        coche2.frenar(30);
        coche2.frenar(100);          // no baja de 0

        coche1.mostrarVelocidad();   // 60 km/h
        coche2.mostrarVelocidad();   // 0 km/h: cada coche tiene su propia velocidad
    }

}
