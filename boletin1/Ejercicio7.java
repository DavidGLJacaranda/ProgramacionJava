package boletin1;

import java.util.Scanner;

public class Ejercicio7 {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Introduce el primer numero: ");
		int numero1 = Integer.valueOf(sc.nextLine());
		
		System.out.println("Introduce el segundo numero: ");
		int numero2 = Integer.valueOf(sc.nextLine());
		
		boolean comprobacion = false;
		
		if (numero1 % numero2 ==0 || numero2%numero1==0) {
			comprobacion = true;
		}
		System.out.println(comprobacion);
		
		sc.close();

	}

}
