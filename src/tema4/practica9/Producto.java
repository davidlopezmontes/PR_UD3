package tema4.practica9;

public class Producto {

    public String nombre;
    public double precio;
    public double IVA;
    private double descuento;

    public Producto(String nom, double p, double IVA) {
        this.nombre = nom;
        this.precio = p;
        this.IVA = IVA;
        this.descuento = 0;
    }

    public Producto(Producto otro){
        this.nombre = otro.nombre;
        this.precio = otro.precio;
        this.IVA = otro.IVA;
        this.descuento = otro.descuento;
    }

    public double calcularPrecioFinal() {
        double prFin = precio + precio * IVA;
        return prFin - prFin * descuento;
    }

    public void setDescuento(double desc) {
        this.descuento = desc;
    }

    @Override
    public String toString() {
        return "Producto ->" +
                " nombre: " + nombre +
                ", precio: " + precio +
                ", IVA: " + IVA +
                ", descuento: " + descuento;
    }
}
