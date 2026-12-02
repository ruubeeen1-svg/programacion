package Condiciona;

import java.util.Scanner;

public class NegativoPositivo {

	public static void main(String[] args) {
		Scanner teclado= new Scanner (System.in);
		System.out.println("Introduzca un numero");
		int numero;
		numero= teclado.nextInt();
		if (numero<0){
	System.out.println ("El numero es negativo");

		} else{
			System.out.println("El numero es positivo");
		}

	}
}
