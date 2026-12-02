package Ejercicio7;


import java.util.Scanner;

public class Ej7 {

    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        int numero = -1;
        int N = (int) (Math.random() * 51);

        while (numero != N) {

            System.out.println("Adivina el número entre 0 y 50:");
            numero = teclado.nextInt();

            if (numero > N) {
                System.out.println("Menor");
            }

            if (numero < N) {
                System.out.println("Mayor");
            }
        }

        System.out.println("¡Has acertado!");

       
    }
}
