package org.abstractmethod;

abstract class Animal
{
	abstract void sound(); //unimplemented method or abstract method
	
	void eat()  //concrete method
	{
		System.out.println("Eating");
	}
	
}

class Dog extends Animal
{

	@Override
	void sound() 
	{
		System.out.println("Barking");
	}
	
}

class Cat extends Animal
{

	@Override
	void sound() 
	{
		System.out.println("Meow");
	}
	
}




public class AbstractMethodImplement 
{

	public static void main(String[] args) 
	{
		Animal a;
		
		a = new Dog();
		a.sound();
		a.eat();
		
		a = new Cat();
		a.sound();
		a.eat();
		
		
	}

}
