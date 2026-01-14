package org.javatopics;

public class IfElseIfExample1 {

	public static void main(String[] args) 
	{
		int mark = 80;
		
		if(mark >= 90)
		{
			System.out.println("Grade A");
		}
		else if(mark >= 70)
		{
			System.out.println("Grade B");
		}
		else if(mark >= 50)
		{
			System.out.println("Grade C");
		}
		else
		{
			System.out.println("Fail");
		}
		

	}

}
