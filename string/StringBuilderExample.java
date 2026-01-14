package org.string;

public class StringBuilderExample {

	public static void main(String[] args) 
	{
		String s = new String("Hello");
		
		s.concat(" World");
		
		System.out.println(s); //Hello //Immutable
		
		
		StringBuilder sb = new StringBuilder("Hello");
		
		sb.append(" World");
		
		System.out.println(sb);  //Mutable
		
		sb.insert(11, " Java");
		
		System.out.println(sb);
		
		sb.delete(5, 11);
		
		System.out.println(sb);
		
		
		System.out.println(sb.reverse());

	}

}
