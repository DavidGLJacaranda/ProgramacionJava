package boletin1;

import java.util.Scanner;

public class Ejercicio5 {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);

        System.out.print("Introduce el primer numero: ");
        int numero1 = Integer.valueOf(sc.nextLine());

        System.out.print("Introduce el segundo numero: ");
        int numero2 = Integer.valueOf(sc.nextLine());

        int contador = 0;

        if (numero2 < 0) {
            for (int i = 0; i < -numero2; i++) {
                contador -= numero1;
            }
        } else {
        	
            for (int i = 0; i < numero2; i++) {
                contador += numero1;
            }
        }

        System.out.println("El resultado de la multiplicacion es " + contador);

        sc.close();
    }
}