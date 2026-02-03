package es.studium;

import java.util.Scanner;
import java.util.InputMismatchException;

public class EjemploInputMismatch 
{
    public static void main(String[] args) 
    {
        Scanner leer = new Scanner(System.in);
        try 
        {
            System.out.print("Ingresa tu edad (número entero): ");
            int edad = leer.nextInt(); // Si el usuario escribe "veinte", lanza la excepción
            System.out.println("Tu edad es: " + edad);
        } 
        catch (InputMismatchException e) 
        {
            System.out.println("Error: Debes ingresar un número entero, no letras.");
        } finally 
        {
            leer.close(); // Solución: Siempre cerramos el Scanner para liberar memoria
            System.out.println("Recurso Scanner cerrado correctamente.");
        }
    }
}
