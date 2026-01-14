package org.arraydemo;

class Student
{
	int rollno;
	String name;
	int[] marks;
}

public class TwoDimArrayExample2 
{

	public static void main(String[] args) 
	{
		Student s = new Student();
		s.rollno = 101;
		s.name = "Raju";
		s.marks= new int[]{50,55,60,65,70};
		
		
		
		System.out.println(s.rollno); //101
		System.out.println(s.name); //Raju
		
		System.out.println(s.marks);
		
		for(int i = 0; i<s.marks.length; i++)
		{
			System.out.println(s.marks[i]);
		}
		
		for(int m:s.marks) //for-each loop
		{
			System.out.println(m);
		}
		
		

	}

}
