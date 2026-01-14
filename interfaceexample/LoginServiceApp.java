package org.interfaceexample;

interface LoginService
{
	void login(String username); 
}

class GoogleLogin implements LoginService
{

	@Override
	public void login(String username) 
	{
		System.out.println(username + " logged in using Google");
	}
}

class FacebookLogin implements LoginService
{

	@Override
	public void login(String username) 
	{
		System.out.println(username + " logged in using Facebook");		
	}
	
}

class LinkedInLogin implements LoginService
{

	@Override
	public void login(String username) 
	{
		System.out.println(username + " logged in using LinkedIn");	
	}
	
}



public class LoginServiceApp 
{

	public static void main(String[] args) 
	{
		LoginService ls;
		
		ls = new GoogleLogin();
		ls.login("monka.r");
		
		ls = new LinkedInLogin();
		ls.login("monika.r");

	}

}
