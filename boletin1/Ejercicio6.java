package boletin1;

import java.util.Scanner;

public class Ejercicio6 {

	public static void main(String[] args) {
		/*
		 * Diseña un programa que realice la operación módulo (%) sobre dos números, 
		 * sin utilizar ni el operador módulo ni la división.
		 */
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Introduce el primer numero: ");
		int numero1= Integer.valueOf(sc.nextLine());
		
		System.out.println("Introduce el segundo numero: ");
		int numero2= Integer.valueOf(sc.nextLine());
		
		int resultado = numero1-numero2;
		
		if (numero2==0) {
			System.out.println("No se puede dividir entre 0");
		}else {
			resultado = numero1;
		}
		
		while (resultado >= numero2) {
			resultado-=numero2;
		}
		System.out.println("El resultado es " +resultado);
		


		sc.close();
	}
	

}
