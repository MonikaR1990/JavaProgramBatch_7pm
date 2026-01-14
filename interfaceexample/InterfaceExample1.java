package org.interfaceexample;

interface Animal
{
	 void sound(); //abstract method
	 
	 default void eat()  //default method
	 {
		 System.out.println("Eating");
	 }
	 
	 static void sleep()  //static method
	 {
		 System.out.println("Sleeping");
	 }
	 
//	 void play() {} //not allow normal method
	 
}

class Dog implements Animal
{

	@Override
	public void sound() 
	{
		System.out.println("Barking");
	}

	

	
}

class Cat implements Animal
{

	@Override
	public void sound() 
	{
		System.out.println("Meowing");
	}
	
}


public class InterfaceExample1 {

	public static void main(String[] args) 
	{
		Animal a;

		a = new Dog();
		a.sound(); //Barking
		a.eat();
		Animal.sleep();
		
		
		a = new Cat();
		a.sound(); //Meowing
		a.eat();
		Animal.sleep();
	}

}
