package boletin2;

public class Ejercicio1 {

	public static void main(String[] args) {
	System.out.println(parImpar("Esto es una cadena","par"));
	System.out.println(parImpar("Esto es una cadena","impar"));
	}
	
	//FOR
	/*
	public static String parImpar(String cadena,String bandera) {
		String resultado = "";
		for(int i=0;i<cadena.length();i++) {
			if (bandera.equals("par")) {
				if(i%2==0) {
					resultado+=cadena.charAt(i);
				}
			}else {
				if(i%2!=0) {
					resultado+=cadena.charAt(i);
				}
				
			}
		}
		
	
		return resultado;
	}
	*/
	
	
	//WHILE
	/*
	public static String parImpar(String cadenas, String banderas) {
	    String resultado = "";
	    int i = 0;

	    while (i < cadenas.length()) {
	        if (banderas.equals("par")) {
	            if (i % 2 == 0) {
	                resultado += cadenas.charAt(i);
	            }
	        } else {
	            if (i % 2 != 0) {
	                resultado += cadenas.charAt(i);
	            }
	        }
	        i++;
	    }

	    return resultado;
	}
	*/
	
	//DO WHILE
	public static String parImpar(String cadena, String bandera) {
	    String resultado = "";
	    int i = 0;

	    if (cadena.length() > 0) {
	        do {
	            if (bandera.equals("par")) {
	                if (i % 2 == 0) {
	                    resultado += cadena.charAt(i);
	                }
	            } else {
	                if (i % 2 != 0) {
	                    resultado += cadena.charAt(i);
	                }
	            }
	            i++;
	        } while (i < cadena.length());
	    }

	    return resultado;
	}
}
