package Ejercicio1;

import java.util.Scanner;

public class Ej1 {

	public static void main(String[] args) {
		Scanner teclado= new Scanner(System.in);
		double numeros[]=new double[10];
		//Pedimos los numeros
		for(int i=0; i<numeros.length;i++) {
			System.out.println("Introduce un numero: ");
			numeros[i]=teclado.nextDouble();
		}
		System.out.println("Los numeros introducidos son: ");
		for(int i=0; i<numeros.length;i++) {
			System.out.println(numeros[i]);
		}

	}

}
