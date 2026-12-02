package Ejercicio2;


public class Ejercicio2 {

    public static void main(String[] args) {

        int[][] numeros = new int[10][10];

        for (int i = 0; i < 10; i++) {

            for (int j = 0; j < 10; j++) {

                numeros[i][j] = (i + 1) * (j + 1);

            }
        }
        for(int i=0; i<10; i++) {
        	for(int j=0; j<10; j++) {
        		System.out.println(numeros [i] [j] + "\t");
        	}
        		
        	
        }
        System.out.println();
        

        
        }
    }

