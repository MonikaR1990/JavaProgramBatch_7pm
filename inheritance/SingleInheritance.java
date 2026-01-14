package org.inheritance;


class Animal //Parent Class
{
	void eat()
	{
		System.out.println("Animals are Eating");
	}
	
	void sleep()
	{
		System.out.println("Animals are sleeping");
	}
	
}


class Dog extends Animal            //Child Class
{
	void bark()
	{
		System.out.println("Dog is Barking");
	}
	
	
}


public class SingleInheritance 
{
	

	public static void main(String[] args) 
	{
		Dog d = new Dog();
		d.bark();
		d.eat();
		d.sleep();
		

	}

}
