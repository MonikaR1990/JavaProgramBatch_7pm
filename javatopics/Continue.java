package org.javatopics;

public class Continue {

	public static void main(String[] args) 
	{
		for(int i = 1; i<=5; i++)
		{
			if(i==3)
			{
				//continue; //skip priniting 3
				
				break; //loop breaks when i = 3
			}
		   System.out.println(i);
		}

	}

}
