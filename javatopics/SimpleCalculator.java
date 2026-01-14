package org.javatopics;

public class SimpleCalculator 
{
	void add(int a, int b)
	{
		int result = a + b;
		System.out.println(result);
	}
	void sub(int a, int b)
	{
		int result = a - b;
		System.out.println(result);
	}
	void mul(int a, int b)
	{
		int result = a * b;
		System.out.println(result);
	}
	void div(int a, int b)
	{
		int result = a / b;
		System.out.println(result);
	}

	public static void main(String[] args) 
	{
		SimpleCalculator calc = new SimpleCalculator();
		
		calc.add(10, 15);
		calc.sub(10, 5);
		calc.mul(5, 5);
		calc.div(10, 2);
		
		

	}

}
