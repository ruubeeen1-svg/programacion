package Ejercicio5;

import java.util.Scanner;

public class Ej5 {

	public static void main(String[] args) {
		Scanner teclado= new Scanner(System.in);
		System.out.println("Introduzca su nombre: ");
		String nombre= teclado.nextLine();
		System.out.println("Introduzca sus apellidos: ");
		String apellidos= teclado.nextLine();
		System.out.println("Introduzca su ciclo formativo: ");
		String cicloFormativo= teclado.nextLine();
		System.out.println("Introduzca su notaAcademica: ");
		int notaAcademica= teclado.nextInt();
		teclado.nextLine();
		
		String textoNota="";
		switch (notaAcademica) {
		case 0: case 1: case 2: case 3: case 4:
			textoNota= "Insuficiente";
			break;
		case 5: case 6:
			textoNota="Bien";
		case 7: case 8:
			textoNota="Notable";
			break;
		case 9: case 10:
			textoNota="Sobresaliente";
			
			break;
		
		}
		System.out.println("Nombre: "+ nombre);
		System.out.println("Apellidos: "+ apellidos);
		System.out.println("Ciclo Formativo: "+ cicloFormativo);
		System.out.println(" Nota : "+ textoNota);
	}

}
