package boletin1;

import java.util.Scanner;

public class Ejercicio15 {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		int numero;
		int numeroMaximo = 0;
		int numeroMinimo = 0;

		for (int i = 1; i <= 10; i++) {

			System.out.println("Introduce un numero");
			numero = Integer.valueOf(sc.nextLine());

			if (i == 1) {
				numeroMaximo = numero;
				numeroMinimo = numero;
			}

			if (numero > numeroMaximo) {
				numeroMaximo = numero;
			}

			if (numero < numeroMinimo) {
				numeroMinimo = numero;
			}
		}

		System.out.println("El valor maximo es: " + numeroMaximo);
		System.out.println("El valor minimo es: " + numeroMinimo);

		sc.close();
	}
}