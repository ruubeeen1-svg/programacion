package Ejercicio5;

import java.util.Scanner;

public class Ej5 {

	public static void main(String[] args) {
		Scanner teclado= new Scanner(System.in);
		System.out.println("Escribe el primer numero: ");
		int num1= teclado.nextInt();
		System.out.println("Escribe el segundo numero: ");
		int num2= teclado.nextInt();
		int suma;
		suma= num1 + num2;
		int resta;
		resta= num1 - num2;
		int multiplicacion;
		multiplicacion= num1*num2;
	    double division;
	    division= num1/num2;
	    double resultado;
	    resultado= suma + resta+ multiplicacion+ division;
	    
	    System.out.println("suma : " + suma);
	    System.out.println(" resta : " + resta);
	    System.out.println(" multiplicacion : "+ multiplicacion);
	    System.out.println(" division : " + division);
	    System.out.println("- - - - - - - - - - - - - - -  ");
	    System.out.println("resultado : " + resultado);

	}

}
