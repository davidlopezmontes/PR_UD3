package tema4.practica1;

public class Coche {

    private String matricula;
    private double velocidad;


    public Coche(String matricula) {
        this.matricula = matricula;
    }

    public String getMatricula() {
        return matricula;
    }

    public void setMatricula(String matricula) {
        this.matricula = matricula;
    }

    public double getVelocidad() {
        return velocidad;
    }

    public void setVelocidad(double velocidad) {
        this.velocidad = velocidad;
    }

    public void acelerar(double incremento) {
        if (incremento > 0) {
            velocidad += incremento;
        }
    }

    public void frenar(double decremento){
        if (decremento > 0) {
            velocidad = Math.max(velocidad - decremento, 0);
        }
    }

    public void mostrarVelocidad () {
        System.out.println("Velocidad = " + velocidad);
    }
}
