package org.polymorphism;

class Calculator
{
	void add(int a, int b)
	{
		System.out.println(a+b);
	}
	
	void add(int a, int b, int c)
	{
		System.out.println(a+b+c);
	}
	
	void add(double a, double b)
	{
		System.out.println(a+b);
	}
	
}






public class MethodOverloadingExample1 
{

	public static void main(String[] args) 
	{
		// Method Overloading //Compile Time Polymorphism
		
		//Method name same but different parameter within same class
		
		
		Calculator c = new Calculator();
		c.add(10, 20);
		c.add(10, 20, 30);
		c.add(10.0, 10.01);
		

	}

}
