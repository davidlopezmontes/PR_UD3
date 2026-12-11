package tema3;

import java.util.Arrays;
import java.util.Random;
import java.util.Scanner;

//Aprender binary search cae 10000% y "el resultado que devuelve si no encuenta nada"
//Recorrer matrices de otra manera, no primero filas y después columnas.
//no recursividad, no teoría
//mirar como recorrer primero por columnas y después filas.
//cuidado con random.nextInt(n, m + 1)
//1.ejercicio binary search
//2.ejercicio de recorrer columnas y despues filas.

public class Ventas {


    public static int[][] crearMatrizVentas(int tiendas, int meses) {
        Random random = new Random();
        int[][] matriz = new int[tiendas][meses];
        for (int fila = 0; fila < matriz.length; fila++) {
            for (int columna = 0; columna < matriz[fila].length; columna++) {
                matriz[fila][columna] = random.nextInt(100, 1001);
            }
        }
        return matriz;
    }

    public static void imprimirMatriz(int[][] ventas) {
        for (int tienda = 0; tienda < ventas.length; ++tienda) {
            System.out.printf("tienda %3d:  ", tienda);
            for (int mes : ventas[tienda]) {
                System.out.printf("ventas: %4d | ", mes);
            }
            System.out.println();
        }
    }

    public static int[] totalPorTienda(int[][] ventas) {
        //int contadorTiendas = 0;

        int contadorTiendas = ventas.length;
        /*
        for (int fila = 0; fila < ventas.length; fila++) {
            contadorTiendas++;
        }*/

        int[] totalVentas = new int[contadorTiendas];
        int totalColumna = 0;

        for (int fila = 0; fila < ventas.length; fila++) {
            totalColumna = 0;
            for (int columna = 0; columna < ventas[fila].length; columna++) {
                totalColumna = totalColumna + ventas[fila][columna];
            }
            totalVentas[fila] = totalColumna;

        }
        return totalVentas;
    }

    public static int tiendaConMasVentas(int[][] ventas) {
        //System.out.println(Arrays.toString(totalPorTienda(ventas)));
        int mayorTotal = 0;
        int indice = 0;
        for (int i = 0; i < ventas.length; i++) {
            if (totalPorTienda(ventas)[i] > mayorTotal) {
                indice = i;
                //System.out.println(i);
                //System.out.println(totalPorTienda(ventas)[i]);
                mayorTotal = totalPorTienda(ventas)[i];
            }
        }
        return indice;
    }

    public static boolean existeTiendaConTotal(int[] totales, int buscado) {
        int[] copia = totales.clone();
        //ordenar antes de binarySearch
        Arrays.sort(copia);
        if (Arrays.binarySearch(copia, buscado) < 0) {
            return false;
        } else {
            return true;
        }
    }

    public static boolean mismasDimensiones(int[][] a, int[][] b) {

        if (a.length != b.length) {
            return false;
        }
        for (int i = 0; i < a.length; i++) {
            if (a[i].length != b[i].length) {
                return false;
            }
        }
        return true;
    }


    static void main(String[] args) {
        int[][] matriz;
        int[] list;
        matriz = crearMatrizVentas(5, 6);
        System.out.println(Arrays.deepToString(matriz));
        imprimirMatriz(matriz);
        System.out.println("Total ventas por mes");
        System.out.println(Arrays.toString(totalPorTienda(matriz)));
        System.out.println("Tienda con mas ventas");
        System.out.println(tiendaConMasVentas(matriz));
        System.out.println("La tienda alcanzó exactamente el total introducido");
        list = totalPorTienda(matriz);
        System.out.println(existeTiendaConTotal(list, 345));
        System.out.println();


        System.out.println("Apartado 6 y 7:");
        int[][] ventasAnio1 = crearMatrizVentas(4, 6);
        int[][] ventasAnio2 = crearMatrizVentas(4, 6);
        System.out.println("¿Mismas dimensiones?");
        System.out.println(mismasDimensiones(ventasAnio1, ventasAnio2));
        System.out.println("Ventas año 1");
        imprimirMatriz(ventasAnio1);
        System.out.println("Ventas año 2");
        imprimirMatriz(ventasAnio2);
        System.out.println("Total ventas por mes año 1");
        System.out.println(Arrays.toString(totalPorTienda(ventasAnio1)));
        System.out.println("Tienda con mas ventas año 1");
        System.out.println(tiendaConMasVentas(ventasAnio1));
        System.out.println("Total ventas por mes año 1");
        System.out.println(Arrays.toString(totalPorTienda(ventasAnio2)));
        System.out.println("Tienda con mas ventas año 2");
        System.out.println(tiendaConMasVentas(ventasAnio2));

        System.out.println("Total a buscar:");
        Scanner sc = new Scanner(System.in);
        int[] list1 = totalPorTienda(ventasAnio1);
        int[] list2 = totalPorTienda(ventasAnio2);
        int totalBuscado = sc.nextInt();
        System.out.println();
        sc.close();
        System.out.println("Lo alcanzó exactamente alguna tienda en el año 1:");
        System.out.println(existeTiendaConTotal(list1, totalBuscado));
        System.out.println("Lo alcanzó exactamente alguna tienda en el año 2:");
        System.out.println(existeTiendaConTotal(list2, totalBuscado));

        System.out.println("¿Se pueden comparar?");
        System.out.println(mismasDimensiones(ventasAnio1, ventasAnio2));

        if (mismasDimensiones(ventasAnio1, ventasAnio2)) {
            int filas = ventasAnio1.length;
            int columnas = ventasAnio1[0].length;
            //int[] totalesColumna = new int[numColumnas];
            int[][] diferencia = new int[filas][columnas];
            for (int i = 0; i < filas; i++) {
                //int suma = 0;
                for (int j = 0; j < columnas; j++) {
                    //suma += matriz[i][j];
                    diferencia[i][j] = ventasAnio2[i][j] - ventasAnio1[i][j];
                }
                //totalesColumna[j] = suma;
            }
            //return totalesColumna;
            imprimirMatriz(diferencia);
        }
    }

}
