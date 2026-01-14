package org.javacollections;

import java.util.Comparator;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.TreeSet;

public class HashSet1 
{
	public static void main(String[] args) 
	{
		 Set<String> set1 = new HashSet<>(); //Not maintain order
		 
		 	set1.add("Java");
	        set1.add("Python");
	        set1.add("Java"); // duplicate
	        set1.add(null);
	        set1.add("C"); //duplicate
	        
	        System.out.println(set1);
	        
	        Set<String> set2 = new LinkedHashSet<>(); //Ordere Maintain
			 
		 	set2.add("Java");
	        set2.add("Python");
	        set2.add("Java"); // duplicate
	        set2.add(null);
	        set2.add("C"); //duplicate
	        
	        System.out.println(set2);
	        
	        
	        Set<String> set3 = new TreeSet<>(Comparator.reverseOrder()); //Ordere Maintain
			 
		 	set3.add("Java");
	        set3.add("Python");
	        set3.add("Java"); // duplicate
	        //set3.add(null);
	        set3.add("C"); //duplicate
	        
	        System.out.println(set3);
	}
}
