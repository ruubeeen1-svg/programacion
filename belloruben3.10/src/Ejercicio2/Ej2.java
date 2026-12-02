package Ejercicio2;

import java.util.Scanner;

public class Ej2 {

	public static void main(String[] args) {
		Scanner teclado= new Scanner(System.in);
		double numeros[]= new double[10];
		double suma=0;
		for(int i=0;i<numeros.length;i++) {
			System.out.println("Introduce un numero: ");
			numeros[i]=teclado.nextDouble();
			suma=suma+ numeros[i];
		}
		System.out.println("La suma de los numeros introducidos es: " + suma);
	}

}
