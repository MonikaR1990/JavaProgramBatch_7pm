package org.exceptionhandling;

public class ThrowChek {

	public static void main(String[] args) 
	{
		ValidationService service = new ValidationService();
		try
		{
		service.checkNumber(0);
		}
		catch(Exception e)
		{
			e.getStackTrace();
			System.out.println(e.getMessage());
		}
		
		System.out.println("Number Checked");
		
		
	}

}
