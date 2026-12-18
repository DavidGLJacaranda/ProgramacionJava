package boletin1;

import java.util.Scanner;

public class Ejercicio11 {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Introduce un numero");
		int numero = Integer.valueOf(sc.nextLine());
		
		System.out.println("Introduce la cantidad de veces que quieres que se sume: ");
		int cantidad = Integer.valueOf(sc.nextLine());
		
		int suma = 0;
		
		if (numero <= 0 || cantidad <=0) {
			System.out.println("Pon numeros enteros: ");
		}else {
			suma= 0;
		}
		for(int i =1;i<=cantidad;i++) {
			suma+=numero+i;
		}
		System.out.println("La suma de los "+ cantidad+"numeros siguientes a "+numero+" es: "+suma);
		
		sc.close();

	}

}
