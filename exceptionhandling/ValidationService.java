package org.exceptionhandling;

public class ValidationService 
{
	public void checkNumber(int num)
	{
		if(num==0)
		{
			throw new RuntimeException("Zero not allowed");
		}
		System.out.println("Valid Number: " + num);
	}
}
