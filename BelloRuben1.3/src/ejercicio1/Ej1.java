package ejercicio1;

import java.util.Scanner;

public class Ej1 {

	public static void main(String[] args) {
	
	Scanner teclado= new Scanner(System.in);
	String nombre, apellidos, fechaNacimiento;
	double salarioBruto, irpf, salarioNeto;
	int anos;
	
	System.out.println("introduzca su nombre");
	nombre=teclado.nextLine();
	
	System.out.println("introduzcas sus apellidos");
	apellidos=teclado.nextLine();
	
	System.out.println("Introduzca su fecha de nacimiento:");
	fechaNacimiento= teclado.nextLine();
		
	System.out.println("Salario bruto:");
	salarioBruto= teclado.nextDouble();
	
	System.out.println("Años trabajando en la empresa:");
	anos= teclado.nextInt();
	
	irpf= salarioBruto *0.15;
	salarioNeto= salarioBruto - irpf;
	
	 double aumento= salarioBruto * 0.02* anos;
	 double salarioTotal= salarioNeto + aumento;
	 
	System.out.println("Estimado " + nombre + apellidos + " su salario bruto es " + salarioBruto + ", teniendo en cuenta un IRPF del 15% su salario neto es " + salarioNeto);
	System.out.println("Debido a sus " + anos + " anos trabajando en la empresa su salario se incrementara en un 2% por cada año.El aumento es de " + aumento + " y el salario total es " + salarioTotal);
	
	 
	 
	  
	  
	
	}

}
