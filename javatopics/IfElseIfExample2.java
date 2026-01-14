package org.javatopics;

public class IfElseIfExample2 {

	public static void main(String[] args) 
	{
		int a = 10;
		int b = 20;
		int c = 30;
		
		if(a>b && a>c)
		{
			System.out.println("A is Greatest Number");
		}
		else if(b>a && b>c) 
		{
			System.out.println("B is Greatest Number");
		}
		else
		{
			System.out.println("C is Greatest number");
		}
		

	}

}
