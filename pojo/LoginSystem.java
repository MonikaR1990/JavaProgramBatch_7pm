package org.pojo;


class Login
{
	private String username = "admin";
	private String password = "admin@123";
	
	
	public boolean login(String user, String pass)
	{
		if(username.equals(user) && password.equals(pass))
		{
		return true;
		}
		else
		{
		return false;
		}
		
	}
	
}


public class LoginSystem 
{

	public static void main(String[] args) 
	{
		Login l = new Login();
		boolean loginResult = l.login("moni", "123");

		System.out.println(loginResult);
	}

}
