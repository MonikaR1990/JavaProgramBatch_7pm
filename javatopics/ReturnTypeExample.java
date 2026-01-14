package org.javatopics;

public class ReturnTypeExample 
{
	
	void add(int a, int b)
	{
		int sum = a + b;
		System.out.println("Void add: " + sum);
	}
	
	int addNumber(int a, int b)
	{
		int sum = a + b;
		return sum;
		
	}
	
	double sumNumber(int a, int b)
	{
		int sum = a + b;
		return sum;
	}
	
	String greet(String msg)
	{
		return msg;
		
	}

	public static void main(String[] args) 
	{
		ReturnTypeExample r = new ReturnTypeExample();
		
		r.add(10, 20); //30
		
		System.out.println("Return type add: " + r.addNumber(10, 20));
		
		r.add(10, 30); //only call
		
		
		int result = r.addNumber(20, 30) + 50; //50
		
		System.out.println(result);
		
		
		double sumNumber = r.sumNumber(20, 20); //40
		
		System.out.println(sumNumber);
		
		String message = r.greet("Welcome");
		
		System.out.println(message);
		
		String newMessage = message.concat(" Back");
		
		System.out.println(newMessage);
		
		System.out.println(r.greet("Welcome"));
		
		

	}

}
