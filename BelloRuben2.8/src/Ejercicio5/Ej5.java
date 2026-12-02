package Ejercicio5;


import java.util.Scanner;

public class Ej5 {

    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        int numero;
        int sumaP = 0, sumaN = 0;
        int positivos = 0, negativos = 0, ceros = 0;

        for (int i = 1; i <= 10; i++) {
            System.out.println("Introduce un número:");
            numero = teclado.nextInt();

            if (numero > 0) {
                sumaP = sumaP + numero;
                positivos++;
            }

            if (numero < 0) {
                sumaN = sumaN + numero;
                negativos++;
            }

            if (numero == 0) {
                ceros++;
            }
        }

        if (positivos > 0) {
            System.out.println("Media positivos: " + (double) sumaP / positivos);
        }

        if (negativos > 0) {
            System.out.println("Media negativos: " + (double) sumaN / negativos);
        }

        System.out.println("Cantidad de ceros: " + ceros);


    }
}
