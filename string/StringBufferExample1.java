package org.string;

public class StringBufferExample1 
{

	public static void main(String[] args) 
	{
		StringBuffer sf = new StringBuffer("Hello"); //mutable
		sf.append(" World");
		
		System.out.println(sf); //Thread-Safe

	}

}
