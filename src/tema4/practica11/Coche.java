package tema4.practica11;

public class Coche {
    private String marca;
    private String modelo;
    private Motor motor;

    public Coche(int cilindrada, int potencia, String marca, String modelo){
        this.motor = new Motor(cilindrada, potencia);
        this.marca = marca;
        this.modelo = modelo;
    }

    public void arrancar(){
        System.out.println("El motor " + motor + " de marca " + marca + " y modelo " + modelo + " está arrancando.");
    }

    public void mostrarDatos(){
        System.out.println("--------Coche--------");
        System.out.println("Motor: " + motor + "\n" + "Marca: " + marca + "\n" + "Modelo " + modelo);
    }
}
