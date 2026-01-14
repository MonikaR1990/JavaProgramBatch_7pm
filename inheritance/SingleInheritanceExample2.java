package org.inheritance;

class Vechicle //Parent Class
{
	String brand; 
	int speed; 
	
	void start()
	{
		System.out.println(brand + "is starting with " + speed);
	}
	
	void stop()
	{
		System.out.println(brand + "is stopping");
	}
}

class Car extends Vechicle //Child Class
{
	String fuelType;
	String color;
	double price;
	
	void showCarDetails()
	{
		System.out.println("Car Brand: " + brand);
		System.out.println("Car color: " + color);
		System.out.println("Car speed: " + speed);
		System.out.println("Car Price: " + price);
		System.out.println("Car fuel type: " + fuelType);
		
	}
	
	
}

public class SingleInheritanceExample2 
{

	public static void main(String[] args) 
	{
		Car c = new Car();
		c.brand = "Toyota";
		c.speed = 120;
		c.fuelType = "Petrol";
		c.price = 4500000;
		c.color = "Red";
		
		c.showCarDetails();
		
		c.start();
		c.stop();

	}

}
