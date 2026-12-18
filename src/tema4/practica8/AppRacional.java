package tema4.practica8;

import java.util.Scanner;

public class AppRacional {

    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String menu = """
                1. Introduce número A
                2. Introduce número B
                3. Suma de A y B
                4. Resta de A y B
                5. Multiplicación de A y B
                6. División de A y B
                7. Son iguales A y B
                8. Salir
                """;

        int opcion = sc.nextInt();

        do{
            switch (opcion){
                case 1:
                    int A = sc.nextInt();
                case 2:
                    int B = sc.nextInt();
                case 3:
                case 4:
                case 5:

                case 6:
                case 7:

                case 8:


            }

        }while(opcion != 0);

    }

}
