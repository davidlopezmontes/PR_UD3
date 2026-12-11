package tema4.practica6;

public class Televisor {

    private static final int VOLUMEN_INICIAL = 5;
    private static final int CANAL_INICIAL = 1;
    private static final int COLOR_INICIAL = 7;
    private int volumen ;
    private int canal;
    private int color;

    public Televisor() {
        this.volumen  = VOLUMEN_INICIAL;
        this.canal = CANAL_INICIAL;
        this.color = COLOR_INICIAL;
    }

    public int getVolumen() {
        return volumen;
    }

    public void setVolumen(int volumen) {
        if(volumen >= 0 && volumen <= 15){
            this.volumen = volumen;
            System.out.println("Volumen: " + volumen);

        }else {
            System.out.println("Volumen: " + volumen);
        }
    }

    public int getCanal() {
        return canal;
    }

    public void setCanal(int canal) {
        if(canal >= 0 && canal <= 10){
            this.canal = canal;
        }
    }

    public int getColor() {
        return color;
    }

    public void setColor(int color) {
        if (color >= 1 && color <= 7) {
            this.color = color;
        }
    }

    public int subirColor(){
        return color == 7 ? 7 : color + 1;

    }

    public int bajarColor(){
        return color == 0 ? 0 : color - 1;
    }

    public void subirCanal(){
        setCanal(canal == 10 ? 0 : canal + 1);
    }

    public void bajarCanal(){
        setCanal(canal == 0 ? 10 : canal - 1);
    }

    public int subirVolumen(){
        return volumen == 15 ? 15 : volumen + 1;
    }

    public int bajarVolumen(){
        return volumen == 0 ? 0 : volumen - 1;
    }
}
