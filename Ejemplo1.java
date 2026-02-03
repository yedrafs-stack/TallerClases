package es.studium;

public class Ejemplo1
{
	public static void main (String args[])
	{
		int i = 0;
		String vectorS [] = {"Hola mundo 1", "Hola mundo 2", "Hola mundo 3"};
		while (i < 4 )
		{
			try 
			{
				System.out.println(vectorS[i]);
			}
			catch(ArrayIndexOutOfBoundsException aioobe)
			{
				System.err.println("Fuera de Rango");//err PARA QUE SALGA EN ROJO
			}
			i++;
		}
	}

}
