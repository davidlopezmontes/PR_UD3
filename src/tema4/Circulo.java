package tema4;

public class Circulo {

    private double radio;

    public Circulo(){
        radio = 20;
    }

    public double getRadio(){
        return radio;
    }

    public void setRadio(double nuevoRadio){
        radio = nuevoRadio;
    }

    public double area(){
        return Math.PI * radio * radio;
    }

    public double diametro(){
        return radio * 2;
    }

    public double circunferencia(){
        return 2 * Math.PI * radio;
    }

}
