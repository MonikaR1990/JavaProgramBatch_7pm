package org.exceptionhandling;

public class NumberFormatException1 {

	public static void main(String[] args) 
	{
		String str = "abc";
		
		String price = "12.34";
		
		try
		{
		double intPrice = Double.parseDouble(price);	
		
		System.out.println(intPrice);
			
		int intStr = Integer.parseInt(str);
		
		System.out.println(intStr);
		
		}
		catch(NumberFormatException n)
		{
			System.out.println(n);
		}
		System.out.println("Hai");
	}

}
