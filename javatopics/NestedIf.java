package org.javatopics;

public class NestedIf {

	public static void main(String[] args) 
	{
		int age = 16;
		boolean isIndian = false;
		boolean hasVoterId = false;
		
		if(age>=18)
		{
			if(isIndian)
			{
				if(hasVoterId)
				{
					System.out.println("Eligible for vote");
				}
				else
				{
					System.out.println("Not able to vote without voter Id");
				}
				
			}
			else
			{
				System.out.println("Not able to vote you should be Indian");
			}
		}
		else
		{
			System.out.println("Not Eligible for Vote");
		}

	}

}
