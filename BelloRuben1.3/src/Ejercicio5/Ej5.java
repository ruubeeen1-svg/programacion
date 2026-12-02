package Ejercicio5;

import java.util.Scanner;

public class Ej5 {

	public static void main(String[] args) {
		Scanner teclado= new Scanner(System.in);
System.out.println("Introduzca un numero: ");
     double num1;
num1=teclado.nextDouble();
System.out.println("Introduzca el segundo numero: ");
    double num2;
num2=teclado.nextDouble();

System.out.println("El numero menor es: " + Math.min(num1, num2));
System.out.println("La potencia es: " + Math.pow(num1, num2));
System.out.println("La raiz cuadrada del primer numero es: " + Math.sqrt(num1));
System.out.println("Número random: " + Math.random());
		
	}

}
