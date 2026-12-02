package Ejercicio6;

import java.util.Scanner;

public class Ej6 {

    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        System.out.println("Introduce el tamaño del array:");
        int n = teclado.nextInt();

        System.out.println("Introduce el valor M:");
        int m = teclado.nextInt();

        int numeros[] = new int[n];

        for (int i = 0; i < numeros.length; i++) {
            numeros[i] = m;
        }

        for (int i = 0; i < numeros.length; i++) {
            System.out.println(numeros[i]);
        }

    }
}