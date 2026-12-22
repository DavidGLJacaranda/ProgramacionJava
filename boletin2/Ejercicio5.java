package boletin2;

public class Ejercicio5 {

	public static void main(String[] args) {
        String palabra = "reconocer";

        if (esPalindromo(palabra)) {
            System.out.println(palabra + " es un palíndromo.");
        } else {
            System.out.println(palabra + " NO es un palíndromo.");
        }
    }

    public static boolean esPalindromo(String texto) {
        String invertida = "";

        for (int i = texto.length() - 1; i >= 0; i--) {
            invertida += texto.charAt(i);
        }

        return texto.equals(invertida);
    }
}
