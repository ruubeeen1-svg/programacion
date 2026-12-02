package Ejercicio5;

import java.util.Scanner;

public class Ej5 {

	public static void main(String[] args) {
		Scanner teclado= new Scanner (System.in);
		int numeros[]= new int[20];
		int suma=0;
		for(int i=0; i<numeros.length; i++) {
			System.out.println("Introduce un numero: "); 
			numeros[i]= teclado.nextInt();
			suma= suma + numeros[i];
			
			
		}
		System.out.println("La suma es: " + suma);
		System.out.println("La media es: " + (suma/numeros.length));

	}

}
