package Ejercicio4;

import java.util.Scanner;

public class Ej4 {

	public static void main(String[] args) {
		Scanner teclado= new Scanner (System.in);
		System.out.println("Introduzca un numero");
		double numero;
		numero= teclado.nextDouble();
		
		System.out.println("El numero en ceil es: " + Math.ceil( numero));
		System.out.println("El numero en floor es: " + Math.floor(numero));
		System.out.println("El numero en round es: " + Math.round(numero));
		

	}

}
