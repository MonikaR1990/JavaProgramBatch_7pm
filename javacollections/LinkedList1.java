package org.javacollections;

import java.util.LinkedList;
import java.util.List;

public class LinkedList1 {

	public static void main(String[] args) 
	{
		List<String> colors = new LinkedList<>(); //Best Practice
		
		//LinkedList<String> color = new LinkedList<>(); //Bad Practice
		
		colors.add("Red");
		colors.add("Blue");	
		colors.add("Blue");
		colors.add("Green");
		colors.add(2, "Black");
		colors.addFirst("White");
		colors.addLast("Purple");
		
		System.out.println(colors);
		
		colors.removeFirst();
		colors.removeLast();
		
		System.out.println(colors);
		
		colors.remove("Black");
		
		System.out.println(colors.contains("Black")); 
		
		System.out.println(colors.isEmpty());
		
		System.out.println(colors.get(0));
		System.out.println(colors.get(1));
		System.out.println(colors.get(2));
		
		colors.set(0, "Orange");
		
		System.out.println(colors);
		
		System.out.println(colors.size());
		
		for(int i = 0; i<colors.size(); i++)
		{
			System.out.println(colors.get(i));
		}
		
		for(String color:colors)
		{
			System.out.println(color);
		}
		
		
		
		
		
		
		
		

	}

}
