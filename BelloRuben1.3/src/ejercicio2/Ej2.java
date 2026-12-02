package ejercicio2;

import java.util.Scanner;

public class Ej2 {

	public static void main(String[] args) {
	Scanner teclado= new Scanner (System.in);	
	
	double euros, pesetas;
	System.out.println("Introduce euros: ");
    euros = teclado.nextDouble();

    pesetas = euros * 166.386;

    System.out.println("Pesetas: " + pesetas);

    System.out.print("Introduce pesetas: ");
    double pesetas2 = teclado.nextDouble();

    double euros2 = pesetas2 / 166.386;

    System.out.println("Euros: " + euros2);

	}

}
