package org.exceptionhandling;

public class Finally1 {

	public static void main(String[] args) 
	{
		
		try
		{
		int a = 10;
		int b = 2;
		int c = a/b;
		
		System.out.println(c);
		}
		catch(ArithmeticException e)
		{
			System.out.println(e);
		}
		finally
		{
			System.out.println("Finally block executed");
		}

	}

}
