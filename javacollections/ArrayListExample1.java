package org.javacollections;

import java.util.ArrayList;
import java.util.List;

public class ArrayListExample1 {

	public static void main(String[] args) 
	{
		
		List<Integer> numbers = new ArrayList<>();
		
		numbers.add(10);
		numbers.add(20);
		numbers.add(30);
		numbers.add(40);
		numbers.add(50);
		
		
		
		numbers.add(60);
		numbers.add(70);
		
		System.out.println(numbers);
		
		numbers.addFirst(0);
		numbers.add(1, 9);
		numbers.addLast(80);
		numbers.add(90);
		
		
		
		System.out.println(numbers);
		
		for(int number:numbers)
		{
			System.out.println(number);
		}
		

	}

}
