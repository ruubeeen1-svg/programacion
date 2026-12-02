package Ejercicio3;

import java.util.Scanner;

public class Ej3 {

	public static void main(String[] args) {
	Scanner teclado= new Scanner(System.in);
	double num1;
	System.out.println("Introduzca el numero 1:");
	  num1 = teclado.nextDouble();
	  
	 double num2;
	 System.out.println("Introduzca el numero 2:");
	 num2= teclado.nextDouble();
	 
	 System.out.println("num1:" + num1);
	 System.out.println("num2:" + num2);
	 
	 double num3=num1 ;
	 num1=num2;
	 num2=num3;

	 System.out.println("\nValores despues del intercambio:\nEl primer numero ahora es " + num1 + "\nEl segundo numero ahora es " + num2);
	}

}
