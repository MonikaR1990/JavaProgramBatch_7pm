package org.javatopics;

public class Fan 
{
	String brand;
	String color;
	int price;
	int speed;
	
	void turnOn()
	{
		System.out.println("Fan is turned on");
	}
	
	void turnOff()
	{
		System.out.println("Fan is turned off");
	}

	public static void main(String[] args) 
	{
		Fan obj = new Fan();
		obj.brand = "Orion";
		obj.color = "red";
		obj.price = 2000;
		obj.speed = 20;
		
		System.out.println(obj.brand);
		System.out.println(obj.color);
		System.out.println(obj.price);
		System.out.println(obj.speed);
		
		obj.turnOn();
		obj.turnOff();
		
		
		

	}

}
