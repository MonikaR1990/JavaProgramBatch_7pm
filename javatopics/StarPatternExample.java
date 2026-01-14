package org.javatopics;

public class StarPatternExample {

	public static void main(String[] args) 
	{
	/*	for(int i = 1; i<=5; i++) //Outer For loop //Row
		{
			for(int j = 1; j<=i; j++) //Inner Loop //Coloum 
			{
				System.out.print("* ");
			}
			
			System.out.println();
		} */
		
		
	/*	for(int i = 5; i>=1; i--) //Outer For loop //Row
		{
			for(int j = 1; j<=i; j++) //Inner Loop //Coloum 
			{
				System.out.print("* ");
			}
			
			System.out.println();
		}	*/
		
		
		String str = "Selenium";
		
		String reversed = "";
	
		
		for(int i = 7; i>=0; i--)
		{
			reversed = reversed + str.charAt(i);
		}
		
		System.out.println(str);
		System.out.println(reversed);
		
		String s1 = "Hello";
		
		s1 =  s1.concat("Java");
		
		
		
		
		
		
		
	}

}
