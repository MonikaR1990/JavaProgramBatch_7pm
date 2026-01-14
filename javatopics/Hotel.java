package org.javatopics;

public class Hotel 
{
	int tea = 10;
	int coffee = 15;
	String menu = "Pongal";
	double billAmount;
	
	void foodReady()
	{
		System.out.println("Food is ready for serveing");
	}
	
	
	

	public static void main(String[] args) 
	{
		Hotel server1 = new Hotel(); //Object creation syntax
		
		System.out.println(server1.tea);
		System.out.println(server1.coffee);
		
		Hotel server2 = new Hotel();
		System.out.println(server2.menu);
		server2.foodReady();
		
		

	}

}
