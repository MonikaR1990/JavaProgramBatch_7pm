package org.javacollections;

import java.util.LinkedList;
import java.util.Queue;

public class LinkedListQueue1 {

	public static void main(String[] args) 
	{
		Queue<String> queue = new LinkedList<>();
		
		queue.add("Job1");
		queue.add("Job2");
		queue.add("Job3");
		
		System.out.println(queue);
		
		System.out.println(queue.peek()); //Job1 //First Element Retrive
		
		System.out.println(queue);
		
		System.out.println(queue.poll());
		
		System.out.println(queue);
		
		
		

	}

}
