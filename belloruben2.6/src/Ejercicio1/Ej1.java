package Ejercicio1;

import java.util.Scanner;

public class Ej1 {

	public static void main(String[] args) {
	    Scanner teclado= new Scanner(System.in);
int num1;
System.out.println("Introduzca el primer numero");
num1= teclado.nextInt();
int num2;
System.out.println("Introduzca el segundo numero");
num2= teclado.nextInt();

    if (num1>num2) {
System.out.println("El primer numero es mayor que el segundo");
	} else if (num1<num2) {
		
         System.out.println("El segundo numero es mayor que el segundo");
         
        }else {
              System.out.println("Los dos numeros son iguales");	
}
}
}	