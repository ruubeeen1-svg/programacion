package Condicional;

import java.util.Scanner;

public class Notas {

	public static void main(String[] args) {
		Scanner teclado= new Scanner(System.in);
		   
		  System.out.println("Dime tu nota:");
		   int nota;
		   nota = teclado.nextInt();
			
		   if (nota >= 1 && nota<=10)
		   //La nota es valida
		   {
		if ( nota>=5) {
			System.out.println("Estas aprobado");
		} else {
			System.out.println("No estas aprobado");
		}
		   } else {
			   	System.out.println("La nota no es valida");
		   }
		   
		   System.out.println("Fin");

	}

}
