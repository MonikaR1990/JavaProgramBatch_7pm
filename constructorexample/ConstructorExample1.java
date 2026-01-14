package org.constructorexample;

class Student
{
	int id; //10
	String name;   //Monika//Instance variable
	
	
	Student(int id, String name)  //Parameterized constructor
	{
		this.id = id;
		this.name = name;
	}
	
	
	void show()
	{
		System.out.println(id + " - " + name);
	}
	
	void display()
	{
		System.out.println(id + " - " + name);
	}
}
public class ConstructorExample1 
{

	public static void main(String[] args) 
	{
		Student s1 = new Student(10, "Monika"); 
			
		
		s1.show();
		//s2.show();

	}

}
