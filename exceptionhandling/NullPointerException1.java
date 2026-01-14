package org.exceptionhandling;

public class NullPointerException1 
{

	public static void main(String[] args) 
	{
		String name = null;
		
		int[] a = {10,20,30};
		
		try
		{
		System.out.println(a.length);
		System.out.println(name.length());
		
		}
		catch(NullPointerException e)
		{
			System.out.println(e);
		}
		System.out.println(name);

	}

}
