package org.exceptionhandling;

public class LoginService 
{
	public void login(String user, String pass) throws InvalidLoginException
	{
		if(user.isEmpty() || pass.isEmpty())
		{
			throw new InvalidLoginException("Invalid Login - Empty Credentials");
		}
		
		System.out.println("Login Successfully");
	}
}
