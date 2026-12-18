package boletin1;

import java.util.Scanner;

public class Ejercicio3 {
	
	public static void main(String[] args) {
		
        Scanner sc = new Scanner(System.in);

        System.out.print("Introduce un número: ");
        int numero = Integer.valueOf(sc.nextLine());

        if (numero < 100) {
            System.out.println("Introduce un numero mayor que 100: ");
        } else {
            int maximo = numero;

            while (numero >= 100) {
                if (numero > maximo) {
                    maximo = numero;
                }
                System.out.print("Introduce un número: ");
                numero = Integer.valueOf(sc.nextLine());
            }

            System.out.println("El número más grande introducido ha sido: " + maximo);
        }

        sc.close();
    }
}
