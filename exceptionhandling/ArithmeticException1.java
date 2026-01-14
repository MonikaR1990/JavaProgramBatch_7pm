package org.exceptionhandling;

public class ArithmeticException1 {

	public static void main(String[] args) 
	{
		try
		{
		int a = 10/0; 
		System.out.println(a);
		System.out.println("Action Performed");
		}
		catch(ArithmeticException e)
		{
			System.out.println("Error msg:" + e);
		}
		

	}

}
