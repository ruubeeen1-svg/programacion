package Ejercicio4;

import java.util.Scanner;

public class Ej4 {

	public static void main(String[] args) {
		Scanner teclado= new Scanner(System.in);
		System.out.println("Introduzca su nombre");
		String nombre= teclado.nextLine();
		System.out.println("Introduzca sus apellidos");
		String apellidos= teclado.nextLine();
		System.out.println("Introduzca su primer importe gastado");
		double importeGastado1= teclado.nextDouble();
		System.out.println("Introduzca su segundo importe gastado");
		double importeGastado2= teclado.nextDouble();
		System.out.println("Introduzca su tercer importe gastado");
		double importeGastado3= teclado.nextDouble();
		double suma=importeGastado1 + importeGastado2 + importeGastado3 ;
		if(suma>=300) {

		      System.out.println("Enhorabuena, tiene un vale descuento de 50 euros");
		      System.out.println("Nombre: " + nombre);
		      System.out.println("Apellidos: " + apellidos);
		      System.out.println("Importe gastado 1: " + importeGastado1);
		      System.out.println("Importe gastado 2: " + importeGastado2);
		      System.out.println("Importe gastado 3: " + importeGastado3);
		}else {
			  System.out.println("Nombre: " + nombre);
			  System.out.println("Apellidos: " + apellidos);
			  System.out.println("Importe gastado 1: " + importeGastado1);
			  System.out.println("Importe gastado 2: " + importeGastado2);
			  System.out.println("Importe gastado 3: " + importeGastado3);
			  System.out.println("Lo sentimos, usted no llega a los 300 euros de importe gastado");
		}

	}

}
