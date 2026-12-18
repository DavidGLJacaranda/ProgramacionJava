package boletin1;

import java.util.Scanner;

public class Ejercicio8 {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		
		System.out.println("Introduce el primer numero: ");
		int numero1 = Integer.valueOf(sc.nextLine());
		
		System.out.println("Introduce el segundo numero: ");
		int numero2 = Integer.valueOf(sc.nextLine());
		
		if (numero1%numero2==0 || numero2%numero1==0) {
			System.out.println("Son numeros primos");
		}else {
			System.out.println("Son numeros coprimos");
		}
		sc.close();

	}

}
