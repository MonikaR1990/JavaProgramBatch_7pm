package org.javacollections;

import java.util.Map;
import java.util.TreeMap;

public class TreeMap1 {

	public static void main(String[] args) 
	{
		Map<Integer, String> map = new TreeMap<>();
		
		map.put(108, "Balu");
		map.put(101, "Latha");
		map.put(102, "Leela");
		map.put(100, "Banu");
		//map.put(null, null);
		map.put(99, null);
		
		System.out.println(map);
		

	}

}
