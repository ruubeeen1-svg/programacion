package Ejercicio7;

import java.util.Scanner;

public class Ej7 {

	public static void main(String[] args) {
		Scanner teclado= new Scanner(System.in);
		System.out.println("Introduce p: ");
		int p= teclado.nextInt();
		System.out.println("Introduce q: ");
		int q= teclado.nextInt();
		int numeros[]= new  int[q-p+1];
		for(int i=0; i<q;i++) {
			numeros[i]= p + i;
		}
		for(int i=0; i<numeros.length; i++) {
			System.out.println(numeros[i]);
		}

	}

}
