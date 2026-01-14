package org.javatopics;

public class TypesOfVariables1 
{
	int empId; //33
	String name; //Aruna
	double salary;  //25000 //instance variable
	static String company = "TCS";
	
	
	void setData(int empId, String name, double salary)
	{
		//empId = 25;
		this.empId = empId;
		this.name = name;
		this.salary = salary;
		System.out.println(empId + " - " + name + " - " + salary +  " - " + company);
	
	}
	
	
	
	
	public static void main(String[] args) 
	{
		TypesOfVariables1 tv = new TypesOfVariables1();
		tv.setData(33, "Aruna", 25000);
		tv.setData(34, "Radha", 27000);
		tv.setData(35, "Leela", 29000);
		
		tv.company = "Wipro";
		
		tv.setData(37, "Mathu", 33000);
		
		System.out.println(tv.company);
		
		TypesOfVariables1.company = "Infosys";
		
		tv.setData(38, "Beena", 18990);
		
		
		
	}

}
