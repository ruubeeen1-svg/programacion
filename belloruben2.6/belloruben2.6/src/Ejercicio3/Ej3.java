package Ejercicio3;

import java.util.Scanner;

public class Ej3 {

	public static void main(String[] args) {
		Scanner teclado= new Scanner(System.in);
		System.out.println("Introduzca su edad");
		int edad= teclado.nextInt();
		teclado.nextLine();
	
		
		if(edad>=18) {
		
			System.out.println("Introduzca su nombre:" );
			String nombre= teclado.nextLine();
			System.out.println("Introduzca su apellido:");
			String apellido= teclado.nextLine();
			System.out.println("Nombre : " + nombre);
            System.out.println("Apellido : " + apellido);
            System.out.println("Edad : " + edad);
            System.out.println("Usted ha sido admitido");
			
		}else {
			System.out.println("Lo sentimos, no tiene la edad requerida para realizar estos estudios.");
		}

	}

}
