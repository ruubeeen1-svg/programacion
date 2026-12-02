package Ejercicio4;

import java.util.Scanner;

public class Ej4 {

	public static void main(String[] args) {
		Scanner teclado= new Scanner(System.in);
		System.out.println("Introduce la primera nota: ");
		int nota1= teclado.nextInt();
		System.out.println("Introduce la segunda nota: ");
		int nota2= teclado.nextInt();
		System.out.println("Introduce la tercera nota: ");
		int nota3= teclado.nextInt();
		System.out.println("Introduce la cuarta nota: ");
		int nota4= teclado.nextInt();
		
		double media= (nota1 + nota2 + nota3 + nota4)/4;
		System.out.println("La nota media es: " + media);
	}

}
