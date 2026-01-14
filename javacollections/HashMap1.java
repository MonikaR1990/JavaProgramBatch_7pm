package org.javacollections;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class HashMap1 {

	public static void main(String[] args)
	{
		//Map -> HashMap, LinkedHashMap, TreeMap, HashTable
		
		List<String> fruits = new ArrayList<>();
		
		Map<Integer, String> map = new HashMap<>();
		
		map.put(101, "Anitha");
		map.put(102, "Priya");
		map.put(103, "Latha");
		map.put(103, "Bala");
		map.put(104, "Bala");
		map.put(null, null);
		map.put(null, null);
		map.put(105, null);
		
		
		
		System.out.println(map);
		
		System.out.println(map.get(102));
		
		map.remove(104);
		
		System.out.println(map);
		
		System.out.println(map.containsKey(105));
		
		System.out.println(map.containsValue("Bala"));
		
		for(Map.Entry<Integer, String> entry : map.entrySet())
		{
			System.out.println(entry.getKey() + " : " + entry.getValue());
		}
		
		
		Map<String, String> nameList = new HashMap<>();
		
		nameList.put("HS0001", "Mani");
		nameList.put("HS0001", "Mani");
		
		System.out.println(nameList);
		
		Map<Object, Object> data = new HashMap<>(); //Heterogenous data
		
		data.put(1, "Java");
		data.put("Python", "2.5");
		
		
		
		

	}

}
