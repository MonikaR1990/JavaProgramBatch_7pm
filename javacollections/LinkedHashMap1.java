package org.javacollections;

import java.util.LinkedHashMap;
import java.util.Map;

public class LinkedHashMap1 
{
	public static void main(String[] args) 
	{
		Map<Integer, String> map = new LinkedHashMap<>();
		
		map.put(1, "Java");
		map.put(2, "Javascript");
		map.put(3, "Selenium");
		map.put(4, "Python");
		
		System.out.println(map);
		
	}
}
