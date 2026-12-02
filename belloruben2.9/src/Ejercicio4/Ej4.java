package Ejercicio4;

import java.util.Scanner;

public class Ej4 {

    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        System.out.println("Introduce un numero:");
        int n = teclado.nextInt();

        for (int i = 1; i <= n; i++) {
            System.out.println(i);
        }

    }
}