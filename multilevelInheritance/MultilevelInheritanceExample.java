package org.multilevelInheritance;

public class MultilevelInheritanceExample 
{

	public static void main(String[] args) 
	{
		
		Dog d = new Dog();
		d.eat();
		d.sleep();
		d.bark();
		
		Puppy p = new Puppy();
		p.eat();
		p.sleep();
		p.bark();
		p.play();
	}

}


//Hospital -> Doctor -> Surgon

//Hospital class //Grand Parent Class

//hospital name
//location

//void hospitalInfo()


//Doctor --> Parent Class

//name
//specilization

//void DoctorInfo()

//Surgon --> Child Class

//surgery type

//void performSurgery(hospital + doctorname + surgertype) //print