package org.exceptionhandling;

public class InvalidLoginException extends Exception
{
	public InvalidLoginException(String msg)
	{
		super(msg);
	}
}
