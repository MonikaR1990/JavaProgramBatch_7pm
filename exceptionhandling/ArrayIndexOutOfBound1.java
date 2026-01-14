package org.exceptionhandling;

public class ArrayIndexOutOfBound1 {

	public static void main(String[] args) 
	{
		try
		{
		int[] a = {10,20,30};
		
		System.out.println(a[1]);
		}
		catch(ArrayIndexOutOfBoundsException e)
		{
		System.out.println(e);
		System.out.println("Array Program");
		}
		
		System.out.println("Array is important");
		
		try
		{
		int[] b = new int[2];
		
		b[0] = 10;
		b[1] = 20;
		b[2] = 30;
		b[3] = 40;
		}
		catch(ArrayIndexOutOfBoundsException e)
		{
			System.out.println(e);
		}
		
		System.out.println("Array printed");
		
		

	}

}
