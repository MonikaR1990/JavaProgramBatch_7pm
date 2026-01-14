package org.abstractmethod;


abstract class Doctor
{
	abstract void consult();
}

class GeneralDoctor extends Doctor
{
	@Override
	void consult() 
	{
		System.out.println("General Consultation Started");
	}
}

class Dentist extends Doctor
{

	@Override
	void consult() 
	{
		
		System.out.println("Dental check up started");
	}
}

class Cardiologist extends Doctor
{

	@Override
	void consult() 
	{
		
		System.out.println("Heart specialist consultation started");
	}
}

public class AbstractMethodImplement2 
{

	public static void main(String[] args) 
	{
		Doctor d;
		
		d = new GeneralDoctor();
		d.consult();
		
		
	}

}
