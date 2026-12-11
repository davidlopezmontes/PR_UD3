package tema4.practica1;

public class Circulo {

    //Aprender binary search cae 10000% y "el resultado que devuelve si no encuenta nada"
    //Recorrer matrices de otra manera, no primero filas y después columnas.
    //no recursividad, no teoría
    //mirar como recorrer primero por columnas y después filas.
    //cuidado con random.nextInt(n, m + 1)
    //1.ejercicio binary search
    //2.ejercicio de recorrer columnas y despues filas.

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

    public String toString(){
        return "Círculo de radio: " + radio;
    }
}
