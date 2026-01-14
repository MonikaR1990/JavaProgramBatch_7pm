package org.javacollections;

import java.util.ArrayList;
import java.util.List;

public class ArrayList2 {

	public static void main(String[] args) 
	{
		List<String> fruits = new ArrayList<>();
		
		fruits.add("Apple");
		fruits.add("Banana");
		fruits.add("Guva");
		fruits.add("Pine Apple");
		fruits.add("Papaya");
		fruits.add("Papaya");
		fruits.add("Papaya");
		fruits.add(null);
		fruits.add(null);
		
		System.out.println(fruits);
		
		System.out.println(fruits.get(3));
		
		fruits.remove(4);
		
		System.out.println(fruits);
		
		//CRUD
		
		fruits.set(5, "Orange");	
		
		System.out.println(fruits);
		
		
		
		System.out.println(fruits.isEmpty());
		
		System.out.println(fruits.contains("Mango"));
		
		int size = fruits.size();
		System.out.println(size);
		
		fruits.clear();
		
		System.out.println(fruits);
		
		for(String fruit:fruits)
		{
			System.out.println(fruit);
		}
		
		List list = new ArrayList(); //No generics
		
		list.add("Latha");
		list.add(1);
		list.add(1.2);
		list.add(true);
		
		System.out.println(list);
		
		
	}

}
