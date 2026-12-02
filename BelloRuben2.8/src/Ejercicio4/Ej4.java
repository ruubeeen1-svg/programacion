

package Ejercicio4;

import java.util.Scanner;

public class Ej4 {

    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        int numero = 1;
        int suma = 0;
        int cantidad = 0;

        while (numero != 0) {
            System.out.println("Introduce un número positivo (0 para terminar):");
            numero = teclado.nextInt();

            if (numero > 0) {
                suma = suma + numero;
                cantidad++;
            }
        }

       System.out.println("Cantidad de numeros: "+ cantidad);
       if(cantidad>0) {
    	   System.out.println("Media: "+ (double) suma/ cantidad);
       }

        
    }
}
