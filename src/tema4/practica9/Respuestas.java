package tema4.practica9;

public class Respuestas {
    static void main(String[] args) {
        Producto p1 = new Producto("ordenador", 800, 0.21);
        Producto p2 = new Producto("barra", 1, 0.04);

        System.out.println("Producto1: " + p1.calcularPrecioFinal());
        System.out.println("Producto2: " + p2.calcularPrecioFinal());

        p1.setDescuento(0.1);
        System.out.println("Producto1: " + p1.calcularPrecioFinal());

        System.out.println(p2);
        p2.nombre = "barra_de_pan";
        System.out.println(p2);

        System.out.println("--------------------------------------------");

        System.out.println(p1);
        p1.IVA = p2.IVA;
        System.out.println(p1);

        //p1.descuento = p2.descuento; no se puede es private el atributo descuento
        System.out.println("--------------------------------------------");
        System.out.println(p1);
        p1 = p2;
        System.out.println(p1);
        System.out.println(p2);

        System.out.println("--------------------------------------------");

        p2.setDescuento(0.5);
        System.out.println(p1);
        System.out.println(p2);

        System.out.println("--------------------------------------------");
        Producto p10 = new Producto(p2);

        p2.setDescuento(0.25);
        p10.setDescuento(0.32);
        System.out.println(p2);
        System.out.println(p10);
    }
}
