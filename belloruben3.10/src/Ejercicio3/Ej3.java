package Ejercicio3;

import java.util.Scanner;

public class Ej3 {

	public static void main(String[] args) {
		Scanner teclado= new Scanner(System.in);
		double numeros[]= new double [10];
		for(int i=0; i<numeros.length; i++) {
			System.out.println("Introduce un numero: ");
			numeros[i]=teclado.nextDouble();
		}
		double maximo= numeros[0];
		                                         
		double minimo= numeros[0];
		for(int i=0; i<numeros.length; i++) {
			
			if(numeros[i]>maximo) {
				maximo=numeros[i];
			}
			if(numeros[i]<minimo) {
				minimo=numeros[i];
			}
		}
		System.out.println("El numero maximo es: "+ maximo);
		System.out.println("El numero minimo es: "+ minimo);

	}

}
