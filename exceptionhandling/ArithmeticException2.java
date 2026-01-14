package org.exceptionhandling;

public class ArithmeticException2 {

	public static void main(String[] args) 
	{
		int total = 100;
		int students = 20;
		
		try
		{
		int avg = total/students;
		System.out.println(avg);
		}
		catch(ArithmeticException e)
		{
			System.out.println("Error message: " + e);
		}
		
		
		

	}

}
