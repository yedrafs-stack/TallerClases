package es.studium;

public class EjemploArrayStore
{
	public static void main(String[] args) {
		Object[] nombres = new String[3]; // El arreglo es de Strings, pero la referencia es Object
	        try 
	        {
	            nombres[0] = 10; // Intentamos meter un Integer en un arreglo de Strings
	        } 
	        catch (ArrayStoreException e) 
	        {
	            System.out.println("Error: No puedes meter un número en un arreglo de texto.");
	        } finally 
	        {
	            System.out.println("Operación finalizada. Sugerencia: Revisa que el tipo de dato coincida con la declaración del arreglo.");
	        }
	    }
	
}
