package Ejercicio8;


import java.util.Scanner;

public class Ej8{
    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        String nombre, apellidos;
        int edad, rutas;

        System.out.print("Nombre: ");
        nombre = teclado.nextLine();

        System.out.print("Apellidos: ");
        apellidos = teclado.nextLine();

        System.out.print("Edad: ");
        edad = teclado.nextInt();

        while (edad <= 17 || edad >= 45) {
            System.out.println("Esa edad no es correcta");
            System.out.print("Edad: ");
            edad = teclado.nextInt();
        }

        System.out.print("Numero de rutas realizadas: ");
        rutas = teclado.nextInt();

        System.out.print("Distancia de la ultima ruta: ");
        double ultimaRuta = teclado.nextDouble();

        double distancia;
        int participantes;
        String ciudad;

        for (int i = 1; i <= 5; i++) {
            System.out.println("Caminata " + i);

            System.out.print("Distancia: ");
           
			distancia = teclado.nextDouble();

            System.out.print("Numero de participantes: ");
            participantes = teclado.nextInt();

            teclado.nextLine();

            System.out.print("Ciudad: ");
            ciudad = teclado.nextLine();
        }

        System.out.println("----- FICHA DE SENDERISMO -----");
        System.out.println("Nombre: " + nombre);
        System.out.println("Apellidos: " + apellidos);
        System.out.println("Edad: " + edad);
        System.out.println("Rutas realizadas: " + rutas);
        System.out.println("Distancia ultima ruta: " + ultimaRuta);

       
    }
}
