package org.exceptionhandling;

public class LoginApp {

	public static void main(String[] args) throws InvalidLoginException 
	{
		LoginService ls = new LoginService();
		
		
		ls.login("monika", "");
		
		System.out.println("Program End");

	}

}
