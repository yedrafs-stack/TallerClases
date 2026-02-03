package es.studium;

public class EjemploNegativeArraySize 
{
    public static void main(String[] args) 
    {
        int tamanoDinamico = -5;
        try 
        {
            int[] miArreglo = new int[tamanoDinamico];
        } 
        catch (NegativeArraySizeException e) 
        {
            System.out.println("Error: No se puede crear un arreglo con tamaño negativo (" + tamanoDinamico + ").");
        } finally 
        {
            tamanoDinamico = 0; // Solución: Reiniciamos la variable a un valor seguro
            System.out.println("Estado de variable corregido a: " + tamanoDinamico);
        }
    }
}
