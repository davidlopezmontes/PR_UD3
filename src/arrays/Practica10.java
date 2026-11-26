package arrays;

import javax.crypto.spec.PSource;
import java.util.Arrays;
import java.util.Random;
import java.util.Scanner;

public class Practica10 {

    static void main(String[] args) {
        double[] notasPar = {0.4, 1.6, 5.2, 3.8, 7.4, 6.5, 8.6, 2.7, 4.8, 9.3};
        double[] notasImp = {0.4, 1.6, 5.2, 3.8, 7.4, 6.5, 8.6, 2.7, 4.8};
        String[] nombres = {"luis", "Ana", "zoe", "Carlos", "beatriz", "Marta", "pedro"};
        int [] n1 = {3, 1, 2};
        int [] n2 = {2, 3, 1};
        int [] sorteo = {2, 8, 22, 34, 40, 49};

        System.out.println("-------Par-------");
        ordenarNotas(notasPar);
        System.out.println("------Impar------");
        ordenarNotas(notasImp);

        System.out.println("------Ordenar Alfabéticamente------");
        ordenarAlfabeticamente(nombres);

        System.out.println("------Mismos Elementos------");
        mismosElementos (n1, n2);

        System.out.println();
        System.out.println("------Primitiva------");

    }

    static void ordenarNotas (double [] notas) {
        double[] ordenadas = Arrays.copyOf(notas, notas.length);
        Arrays.sort(ordenadas);
        int n = ordenadas.length;
        double mediana;

        if(n%2 ==1){
            mediana = ordenadas[n/2];
        }
        else{
            mediana =(ordenadas[n/2-1] + ordenadas[n/2]) / 2; //la mediana cuando es par es los 2 del medio/2
        }

        System.out.println("Ordenada: " + Arrays.toString(ordenadas));
        System.out.println("Mínima: " + ordenadas[0]);
        System.out.println("Máxima: " + ordenadas[ordenadas.length - 1]);
        System.out.println("Mediana: " + mediana);
    }

    //con copyOfRange()
    static void ordenarAlfabeticamente (String [] nom) {
        Arrays.sort(nom, String.CASE_INSENSITIVE_ORDER);
        System.out.println(Arrays.toString(nom));

        if (nom.length > 3){
            String[] tresPrimeros =  Arrays.copyOfRange(nom, 0, 3);
            System.out.println(Arrays.toString(tresPrimeros));
            String[] tresUltimos =  Arrays.copyOfRange(nom, nom.length - 3, nom.length);
            System.out.println(Arrays.toString(tresUltimos));
        }
    }
    //mirar binarySearch
    static void mismosElementos (int[] a, int[] b) {
        int[] copiaA = Arrays.copyOf(a, a.length);
        int[] copiaB = Arrays.copyOf(b, b.length);
        Arrays.sort(copiaA);
        Arrays.sort(copiaB);
        Arrays.equals(copiaA, copiaB);
        System.out.println("Los arrays tienen la misma longitud y los mismos elementos en el mismo orden: " + Arrays.equals(copiaA, copiaB));
    }

    //to_do: sin acabar
    static void sorteo (int nPrim){
        Scanner sc = new Scanner(System.in);
        Random r = new Random();

        int nPrimitiva = sc.nextInt();
        //Arrays.binarySearch(nPrim, 3);
    }


}
