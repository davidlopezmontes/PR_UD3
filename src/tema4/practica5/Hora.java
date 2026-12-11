package tema4.practica5;

public class Hora {

    private int horas, minutos, segundos;

    public int getHoras() {
        return horas;
    }

    public int getMinutos() {
        return minutos;
    }

    public int getSegundos() {
        return segundos;
    }

    public Hora (int horas, int minutos, int segundos){
        this.horas = horas;
        this.minutos = minutos;
        this.segundos = segundos;
    }

    public void setHoras(int horas) {
        if (horas >= 0 && horas <= 23) {
            this.horas = horas;
        }
    }

    public void setMinutos(int minutos) {
        if (minutos >= 0 && minutos <= 59) {
            this.minutos = minutos;
        }
    }

    public void setSegundos(int segundos) {
        if (segundos >= 0 && segundos <= 59){
            this.segundos = segundos;
        }
    }

    public int aSegundos(){

        return horas * 60 * 60 + minutos * 60 + segundos;
    }

    public void avanzarSegundo(){
        if (segundos == 60){
            segundos = 0;
            minutos++;
            if (minutos == 60){
                minutos = 0;
                horas++;
                if(horas == 24){
                    horas = 0;
                }
            }
        }
    }

    @Override
    public String toString() {
        //System.out.printf(":[%02d]", horas, minutos, segundos);
        String formato = "";

        return String.format(formato, ":[%02d]", horas, minutos, segundos);
    }

}
