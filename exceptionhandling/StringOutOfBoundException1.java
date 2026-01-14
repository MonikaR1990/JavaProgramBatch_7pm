package org.exceptionhandling;

public class StringOutOfBoundException1 {

	public static void main(String[] args) 
	{
		String str = "Java";
		
		try
		{
			
		//System.out.println(str.charAt(4));
		System.out.println(str.substring(0, 5)); //Ja
		}
		catch(StringIndexOutOfBoundsException se)
		{
			System.out.println(se);
		}
		System.out.println("String Printed " + str);

	}

}
