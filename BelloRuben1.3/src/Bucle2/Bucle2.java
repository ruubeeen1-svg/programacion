/*
 * Objetivo:pedir numeros y sumarlos mientras no sean negativos
 * Autor: ruben
 */

package Bucle2;

import java.util.Scanner;

public class Bucle2 {

	public static void main(String[] args) {
		Scanner teclado= new Scanner(System.in);
		int numero;
		int suma=0;
		System.out.println("Dime un numero: (para terminar en negativo)");
		numero= teclado.nextInt();
		 while (numero>=0) {
			 suma= suma + numero;
			 System.out.println("Dime un numero: (para terminar en negativo)");
			 numero= teclado.nextInt();
		 }
System.out.println("La suma es:" + suma);
	}

}
