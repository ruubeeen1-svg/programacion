package Ejercicio6;


import java.util.Scanner;

public class Ej6{

    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        int numero = 0;

       while (numero>=0) {
    	   System.out.println("Introduzca un numero ( negativo para terminar) ");
    	   numero= teclado.nextInt();
    	   if(numero>=0) {
    		   System.out.println("Su raiz cuadrada es: " +  (numero * numero));
    		   
    	   }
       }

        
    }
}
