package org.hybridinheritance;

class Person
{
	String name;
	int age;
	
	
	void showDetails()
	{
		System.out.println("Name: " + name);
		System.out.println("Age: " + age);
	}
}

class Student extends Person
{
	int rollNo;
	
	void rollNumber()
	{
		System.out.println("Student Roll No : " + rollNo);
	}
}

class Teacher extends Person
{
	String subject;
	
	void tech()
	{
		System.out.println("Teacher Teaching: " + subject);
	}
}

class HOD extends Teacher
{
	String branch;
	
	void manageBranch()
	{
		System.out.println("HOD managing the Branch: " + branch);
	}
}

class Staff extends Person
{
	String department;
	
	void support()
	{
		System.out.println("Staff working in : " + department);
	}
}

class ClassLeader extends Student
{
	String className;
	
	void leadClass()
	{
		System.out.println("Class Leader of: " + className);
	}
}


public class HybrirdInheritanceExample 
{

	public static void main(String[] args) 
	{
		ClassLeader cl = new ClassLeader();
		cl.rollNo = 1;
		cl.name = "Arjun";
		cl.age = 12;
		cl.className = "6th A";
		
		cl.showDetails();
		cl.rollNumber();
		cl.leadClass();
		
		HOD hd = new HOD();
		hd.name = "Arul";
		hd.age = 55;
		hd.subject = "Software Testing";
		hd.branch = "Computer Science Engineering";
		
		hd.showDetails();
		hd.tech();
		hd.manageBranch();
		
		
		
	}

}
