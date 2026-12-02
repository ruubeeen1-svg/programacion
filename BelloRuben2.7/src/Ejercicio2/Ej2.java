package Ejercicio2;

import java.util.Scanner;

public class Ej2 {

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        System.out.println("Introduzca su nombre: ");
        String nombre = teclado.nextLine();

        System.out.println("Introduzca sus apellidos: ");
        String apellidos = teclado.nextLine();

        System.out.println("Introduzca su edad: ");
        int edad = teclado.nextInt();

        System.out.println("Introduzca su salario: ");
        double salario = teclado.nextDouble();

        int annoExperiencia;
        int proyectosTrabajado;

        if (salario > 30000 || edad > 45) {
            System.out.println("Lo sentimos pero no cumple con nuestro perfil");
        } else {
            System.out.println("Años de experiencia: ");
            annoExperiencia = teclado.nextInt();

            System.out.println("Proyectos trabajados: ");
            proyectosTrabajado = teclado.nextInt();

            if (annoExperiencia > 2 && proyectosTrabajado > 3) {
                System.out.println("Enhorabuena. Ha sido contratado.");
                if(proyectosTrabajado>5 || annoExperiencia>5) {
                	System.out.println("Su salario anual es de 30.000 euros");
               
                }else {
                	System.out.println("Su salario anual es de 25.000 euros");
                }
            } else {
                System.out.println("Lo sentimos pero no cumples con nuestro perfil");
            }
        }

       
    }
}
