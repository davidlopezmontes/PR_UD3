package tema4.practica4;

import java.util.Random;

public class Password {
    private static final  int LONGITUD_POR_DEFECTO = 8;
    private static final String PASSWORD = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789";

    private int longitud;
    private String password;

    public Password() {
        this(LONGITUD_POR_DEFECTO);

    }

    public Password(int longitud) {
        setLongitud(longitud);
    }

    public int getLongitud() {
        return longitud;
    }

    public void setLongitud(int longitud) {
        this.longitud = longitud > 0 ? longitud : LONGITUD_POR_DEFECTO;
        this.generarPassword();
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
    private String generarPassword(){
        Random random = new Random();
        String contrasenha = "";

        for (int i = 0; i < longitud; i++){
            contrasenha += PASSWORD.charAt(random.nextInt(PASSWORD.length()));
        }
        return contrasenha;
    }

    public boolean esFuerte(String contrasenha){
        int contMayus = 0;
        int contMinus = 0;
        int contNum = 0;

        for (int i = 0; i < contrasenha.length(); i++){
            if(contrasenha.charAt(i) <= 'A' || (contrasenha.charAt(i)) <= 'Z') {
                contMayus ++;
            }

            if((contrasenha.charAt(i) >= 'a') || (contrasenha.charAt(i) <= 'z')){
                contMinus ++;
            }

            if(contrasenha.charAt(i) >= 48 || contrasenha.charAt(i) <= 57){
                contNum ++;
            }
        }

        for (int i = 0; i < contrasenha.length(); i++){
            if(contrasenha.charAt(i) <=90){
                contMayus ++;
            }
        }

        return contMayus > 2 && contMinus > 1 && contNum > 5;
    }
}
