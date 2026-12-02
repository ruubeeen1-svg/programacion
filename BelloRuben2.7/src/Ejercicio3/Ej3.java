package Ejercicio3;

import java.util.Scanner;

public class Ej3 {

	public static void main(String[] args) {
		Scanner teclado= new Scanner(System.in);
		System.out.println("Introduce una nota del 0 al 10: ");
		int nota= teclado.nextInt();
		
		switch (nota) {
		case 1: case 2: case 3: case 4:
			System.out.println("Insuficiente");
			break;
		case 5:
			System.out.println("Suficiente");
			break;
		case 6: 
			System.out.println("Bien");
			break;
		case 7: case 8:
			System.out.println("Notable");
			break;
		case 9: case 10:
			System.out.println("Sobresaliente");
			
			default:
				System.out.println("La nota introducida es incorrecta");
			
			
		}

	}

	
		
	}


