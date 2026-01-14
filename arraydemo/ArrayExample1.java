package org.arraydemo;

public class ArrayExample1 
{

	public static void main(String[] args) 
	{
		//String name = "Monika", "Raghu", "Jegathesh", 1, 2; Wrong
		
		//array
		
		//int[] mark = {35,45,55,65,75}; //Array declaration
		
		int mark[] = {35,45,55,65,75};  //5 //Direct Declaration
		
		String[] color = {"Red", "Blue", "Greee"}; //3
		
		String splColor = "Megenta";
		
		
		
		int[] a = new int[5]; //Assign value one by one
		
		a[0] = 10;
		a[1] = 20;
		a[2] = 30;
		a[3] = 40;
		a[4] = 50;
		
		System.out.println(color[1]);
		
		System.out.println(mark[4]);
		
		System.out.println(a.length); //5
		
		System.out.println(mark.length);
		
		
		System.out.println(color[1]);
		System.out.println(color[2]);
		//System.out.println(color[3]);
		
		for(int i = 0; i<a.length; i++)  ///for(int i = 0; i<5; i++)
		{
			System.out.println(a[i]);
		}
		
		for(int i = 0; i<color.length; i++)
		{
			System.out.println(color[i]);
		}
		
		
		
		
		
		
		

	}

}
