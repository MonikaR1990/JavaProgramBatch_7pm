package org.javatopics;

public class TypesOfVariables 
{
	String name; //Malar
	int age;
	double mark; //Instace Variable
	
	
	void setData(String n, int a, double m) //local variable
	{
		name = n; //name = meena;
		age = a;  //age = 22
		mark = m; //mark = 98

		System.out.println("Your Name: " + name);
		System.out.println("Your Age: " + age);
		System.out.println("Total Marks: " + mark);
		
	}
	
	void setDetails(String name, int age, double mark) //local variable
	{
		this.name = name;
		this.age = age;
		this.mark = mark;
		
		System.out.println("Name - " + name);
		System.out.println("Age - " + age);
		System.out.println("Mark - " + mark);
		
		
		
	}
	
	
	
	/*
	
	public void show()
	{
		int age = 25; //local variable
		System.out.println(age);
		System.out.println(mark);
		System.out.println(name);
		
	}
	
	public void display()
	{
		int age = 33;
		System.out.println(age);
		
		age = age * 2;
	}
	
	*/


	public static void main(String[] args) 
	{
		
		TypesOfVariables ty = new TypesOfVariables();
		//ty.show();

		
		//ty.mark = 100;
		
		//ty.show();
		
		ty.setData("Meena", 22, 98.00);
		
		ty.setDetails("Malar", 21, 94);
		
		
		System.out.println(ty.name);
		
	}

}
