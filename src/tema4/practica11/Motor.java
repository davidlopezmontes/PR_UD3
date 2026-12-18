package tema4.practica11;

public class Motor {
    private int cilindrada;
    private int potencia;

    public Motor(int cilindrada, int potencia){
        this.cilindrada = cilindrada;
        this.potencia = potencia;
    }

    @Override
    public String toString() {
        return cilindrada + "cc y " + potencia + "CV";
    }

}
