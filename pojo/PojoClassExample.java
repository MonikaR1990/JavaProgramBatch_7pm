package org.pojo;

class Employee
{
	private String name; //mala
	private int empId;
	
	
	public void setName(String name)
	{
		this.name = name;
	}
	public String getName()
	{
		return name;	//mala
	}
	
	public void setempId(int empId)
	{
		if(empId>100)
		{
		this.empId = empId;
		}
	}
	
	public int getempId()
	{
		return empId;	
	}
}




public class PojoClassExample 
{

	public static void main(String[] args) 
	{
		//Plain Old Java Object
		
		Employee e = new Employee();
		e.setName("Mala");
		e.setempId(101);
		
		
		
		System.out.println(e.getempId());
		System.out.println(e.getName());
		
	}

}
