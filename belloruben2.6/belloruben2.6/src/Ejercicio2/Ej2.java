package Ejercicio2;

import java.util.Scanner;

public class Ej2 {

	public static void main(String[] args) {
		Scanner teclado= new Scanner(System.in);
		String nombre;
        System.out.println("Introduzca su nombre: ");
        nombre= teclado.nextLine();
        
        System.out.println("Introduzca su edad: ");
        int edad= teclado.nextInt();
        
        System.out.println("Introduzca su nota academica: ");
        int notaAcademica=teclado.nextInt();
        
        if (edad>=18 && notaAcademica>=7) {
        	System.out.println(nombre + ",usted ha sido admitido en el curso, cumple las condiciones requeridas ");
        	
        }else {
        	System.out.println(nombre + ",lo sentimos, no ha sido admitido en el curso ya que no cumple los requisitos minimos");
        	
        }
        	
        
		

	}

}
