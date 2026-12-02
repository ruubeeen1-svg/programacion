/*
 * Objetivo: pedir numeros y sumarlos mientras sean !=0
 * Autor=:ruben
 * Fecha: 5/10/26
 */

package bucles;

import java.util.Scanner;

public class BucleWhile {

	public static void main(String[] args) {
	Scanner teclado= new Scanner(System.in);
	
	int numero ;
	int suma=0;
	
	System.out.println("Dime un numero:(para terminar 0)");
	numero= teclado.nextInt();
	
	while (numero !=0) {
		suma= suma + numero;
		System.out.println("Dime un numero:(para terminar 0)");
		numero= teclado.nextInt();
	}
System.out.println("La suma es:" + suma);
	}

}
