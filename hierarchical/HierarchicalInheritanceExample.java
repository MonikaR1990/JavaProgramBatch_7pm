package org.hierarchical;

class Vechicle //Parent Class
{
	void start()
	{
		System.out.println("Starting...");
	}
	void stop()
	{
	 System.out.println("Stopping");
	}
}

class Car extends Vechicle
{
	void gear()
	{
		System.out.println("Gearing");
	}

}

class Bike extends Vechicle
{
	void rise()
	{
		System.out.println("Rising");
	}
}

class Bus extends Vechicle
{
	void seat()
	{
		System.out.println("Seating");
	}
}




public class HierarchicalInheritanceExample 
{

	public static void main(String[] args) 
	{
		Bus b = new Bus();
		b.start();
		b.stop();
		b.seat();

	}

}
