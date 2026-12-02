package Ejercicio4;

import java.util.Scanner;

public class Ej4 {

    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        int numeros[] = new int[20];

        int positivos = 0;
        int negativos = 0;

        for (int i = 0; i < numeros.length; i++) {
            System.out.println("Introduce un numero:");
            numeros[i] = teclado.nextInt();
        }

        for (int i = 0; i < numeros.length; i++) {

            if (numeros[i] > 0) {
                positivos = positivos + numeros[i];
            } else if (numeros[i] < 0) {
                negativos = negativos + numeros[i];
            }
        }

        System.out.println("Suma de positivos: " + positivos);
        System.out.println("Suma de negativos: " + negativos);

    }
}