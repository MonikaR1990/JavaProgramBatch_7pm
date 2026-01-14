package org.exceptionhandling;

public class Throw1 
{
	static void checkAge(int age)
	{
		if(age>=18)
		{
		throw new RuntimeException("Not Eligible - Age must be 18");
		}
		
		System.out.println("Eligible for Register");
		
	}
	
	
	

	public static void main(String[] args)
	{
		try
		{
		checkAge(21);
		}
		catch(Exception e)
		{
			System.out.println(e.getMessage());
		}
		System.out.println("Program End");
	}

}
