package org.javatopics;

public class IfElseIfExample3 
{
	public static void main(String[] args) 
	{
		String role = "buyer";
		
		if(role.equals("admin")) 
		{
			System.out.println("Redirect to Admin Dashboard open");
		}
		else if(role.equals("seller"))
		{
			System.out.println("Redirect to Seller Dashboard open");
		}
		else if(role.equals("customer"))
		{
			System.out.println("Redirect to Customer Dashboard open");
		}
		else
		{
			System.out.println("Wrong Role");
		}
	}
}
