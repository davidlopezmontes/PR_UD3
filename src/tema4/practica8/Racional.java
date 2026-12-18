package tema4.practica8;

import tema4.practica1.Coche;

import java.lang.classfile.attribute.SourceDebugExtensionAttribute;
import java.util.Scanner;

public class Racional {
    private int numerador;
    private int denominador;
    private static int contadorRac;

    public Racional(int numerador, int denominador){
        contadorRac++;

        this.numerador = numerador;
        if (denominador == 0){
            denominador = 1;
            System.out.println("El denominador es 0 por lo que pasa a 1");
        }
        if(denominador < 0) {
            numerador = -1 * numerador;
            denominador = -1 * denominador;
        }
        this.numerador = numerador/mcd(numerador, denominador);
        this.denominador = denominador/mcd(numerador, denominador);
    }

    public static int mcd(int a, int b) {
        a = Math.abs(a);
        b = Math.abs(b);
        while (b != 0) {
            int resto = a % b;
            a = b;
            b = resto;
        }
        return a == 0 ? 1 : a;
    }

    public static int getCantidadRacionales(){
        return contadorRac;
    }

    public Racional sumar(Racional otro){
        return new Racional(((numerador * otro.denominador) + (otro.numerador * denominador)), denominador * otro.denominador);
    }

    public Racional restar(Racional otro){
        return new Racional (((numerador * otro.denominador) - (otro.numerador * denominador)), denominador * otro.denominador);
    }

    public Racional multiplicar(Racional otro){
        return new Racional (numerador * otro.numerador, denominador * otro.denominador);
    }

   /* public Racional dividir(Racional otro){
        return new Racional (numerador * );
    }*/



}
