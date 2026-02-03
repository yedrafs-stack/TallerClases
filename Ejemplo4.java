package es.studium;

public class Ejemplo4
{
	public static void main(String args[])
	{
		int valor=5, cero=0;
		int[] array = {1, 2, 3};
		try
		{
			valor = valor/cero; // DIVISION POR CERO
			array[4]= 5; // ACCESO A UNA POSICION NO DISPONIBLE
		}
		catch(ArithmeticException e)
		{
			System.err.println( "División por cero" );
		}
		catch(Exception e)
		{
			System.err.println( "Se ha producido un error:"+e.getMessage());
		}
		finally
		{
			System.err.println("Esto se mostrará siempre");
		}
	}
}
