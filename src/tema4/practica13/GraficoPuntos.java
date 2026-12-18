package tema4.practica13;

import java.util.ArrayList;


public class GraficoPuntos {
    private ArrayList<Punto> puntos = new ArrayList<>();

    public GraficoPuntos(){
        this.puntos = new ArrayList<>();
    }

    public void anadirPunto(Punto p){
        if (p.getX() < 0 && p.getY() <0){
            for (Punto pt : puntos){
                if (pt.getX() == p.getX() && pt.getY() == p.getY()){
                    System.out.println("El punto no cumple las condiciones para añadirse");
                }
            }

        } else {
            puntos.add(new Punto(1,1));
        }


    }


}
