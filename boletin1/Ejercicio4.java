package boletin1;

import java.util.Scanner;

public class Ejercicio4 {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		System.out.print("Introduce un numero: ");
        int numero = Integer.valueOf(sc.nextLine());

        int contador = 0;
        int max = numero;
        int suma = 0;

        while (numero >= 0 && numero <= 10000) {
            contador += 1;
            suma += numero;
            System.out.println(numero);

            if (numero > max) {
                System.out.println("El numero " + numero + " es mayor que el numero maximo " + max);
            } else {
                System.out.println("El numero " + numero + " es menor que el numero maximo " + max);
            }

            System.out.print("Introduce un numero entre el 0 y el 10000: ");
            numero = Integer.valueOf(sc.nextLine());

            if (contador > 0) {
                double resultado = (double) suma / contador;
                System.out.println("Se ha introducido un total de " + contador + " de numeros, con el maximo de " + max + " y una media de " + resultado);
            } else {
                System.out.println("Introduce un numero valido");
            }
        }
        sc.close();
    }
}
            
    
