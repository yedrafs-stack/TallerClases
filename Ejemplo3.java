package es.studium;

public class Ejemplo3
{
	public static void main(String args[])
	{
		int valor=5, cero=0;
		int[] array = {1, 2, 3};
		try
		{
			try
			{
				valor = valor/cero; // DIVISION POR CERO
				array[4]= 5; // ACCESO A UNA POSICION NO DISPONIBLE
			}
			catch(ArithmeticException e)
			{
				System.out.println( "División por cero" );
				throw e;
			}
			catch(Exception e)
			{
				System.out.println("Se ha producido un error:"+e.getMessage());
			}
		}
		catch(Exception e)
		{
			System.out.println( "Se ha producido otro error:"+ e.getMessage());
		}
	}
}
