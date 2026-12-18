package boletin1;

import java.util.Scanner;

public class Ejercicio14 {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		
		System.out.println("Introduce el primer numero: ");
		int numero=Integer.valueOf(sc.nextLine());
		
		while(numero>=0) {
			System.out.println(Math.pow(numero, 2));
			
			System.out.println("Introduce el primer numero: ");
			numero=Integer.valueOf(sc.nextLine());
		}
		
		sc.close();

	}

}
