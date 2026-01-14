package org.javatopics;

public class SimpleIF {

	public static void main(String[] args) 
	{
		int number = 33;
		
		if(number >= 18)
		{
			System.out.println("Eligible for Vote");
		}
		else
		{
			System.out.println("Not Eligible for vote");
		}
		
		if(number %2 == 0)
		{
			System.out.println("Even Number");
		}
		else
		{
			System.out.println("Odd Number");
		}

	}

}
